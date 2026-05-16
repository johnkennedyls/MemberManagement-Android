package com.example.membermanagement.data.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.example.membermanagement.data.models.Miembro;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import java.util.ArrayList;
import java.util.List;

public class MemberRepository {

    private static MemberRepository instance;
    private final FirebaseFirestore db;
    private final MutableLiveData<List<Miembro>> recentMembersLive = new MutableLiveData<>();
    private final MutableLiveData<Integer> activeCountLive = new MutableLiveData<>();

    private MemberRepository() {
        db = FirebaseFirestore.getInstance();
        db.enableNetwork();
    }

    public static synchronized MemberRepository getInstance() {
        if (instance == null) {
            instance = new MemberRepository();
        }
        return instance;
    }

    public LiveData<Integer> getActiveMembersCount() {
        if (activeCountLive.getValue() == null) {
            db.collection("miembros")
                    .whereEqualTo("estado", "ACTIVO")
                    .addSnapshotListener((snapshots, e) -> {
                        if (e == null && snapshots != null) {
                            activeCountLive.postValue(snapshots.size());
                        }
                    });
        }
        return activeCountLive;
    }

    public LiveData<List<Miembro>> getRecentMembers(int limit) {
        if (recentMembersLive.getValue() == null) {
            db.collection("miembros")
                    .orderBy("fechaRegistro", Query.Direction.DESCENDING)
                    .limit(limit)
                    .addSnapshotListener((snapshots, e) -> {
                        if (e != null || snapshots == null) return;
                        List<Miembro> list = new ArrayList<>();
                        for (QueryDocumentSnapshot doc : snapshots) {
                            Miembro miembro = doc.toObject(Miembro.class);
                            miembro.setIdMiembro(doc.getId());
                            list.add(miembro);
                        }
                        recentMembersLive.postValue(list);
                    });
        }
        return recentMembersLive;
    }

    public LiveData<Miembro> getMemberById(String idMiembro) {
        MutableLiveData<Miembro> result = new MutableLiveData<>();
        db.collection("miembros").document(idMiembro)
                .addSnapshotListener((doc, e) -> {
                    if (e == null && doc != null && doc.exists()) {
                        Miembro miembro = doc.toObject(Miembro.class);
                        if (miembro != null) miembro.setIdMiembro(doc.getId());
                        result.postValue(miembro);
                    } else {
                        result.postValue(null);
                    }
                });
        return result;
    }

    public void refreshCache() {
        db.collection("miembros").whereEqualTo("estado", "ACTIVO").get();
        db.collection("miembros").orderBy("fechaRegistro", Query.Direction.DESCENDING).limit(20).get();
    }
}
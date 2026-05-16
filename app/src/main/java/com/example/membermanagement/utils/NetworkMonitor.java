package com.example.membermanagement.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import androidx.lifecycle.LiveData;

public class NetworkMonitor extends LiveData<Boolean> {
    private final ConnectivityManager cm;
    private final ConnectivityManager.NetworkCallback callback;

    public NetworkMonitor(Context context) {
        cm = (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        callback = new ConnectivityManager.NetworkCallback() {
            @Override public void onAvailable(Network network) { postValue(true); }
            @Override public void onLost(Network network) { postValue(false); }
        };
        NetworkRequest request = new NetworkRequest.Builder().build();
        cm.registerNetworkCallback(request, callback);
        postValue(cm.getActiveNetwork() != null);
    }

    public void destroy() { cm.unregisterNetworkCallback(callback); }
}
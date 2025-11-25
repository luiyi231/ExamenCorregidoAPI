package com.example.examenapi;

import android.net.ConnectivityManager;
import android.net.Network;

public class NetworkUtils extends ConnectivityManager.NetworkCallback {

    public interface NetworkListener {
        void onNetworkAvailable();
        void onNetworkLost();
    }

    private NetworkListener listener;

    public NetworkUtils(NetworkListener listener) {
        this.listener = listener;
    }

    @Override
    public void onAvailable(Network network) {
        listener.onNetworkAvailable();
    }

    @Override
    public void onLost(Network network) {
        listener.onNetworkLost();
    }
}


package com.example.myapp;

import android.app.Application;
import android.os.StrictMode;

public class MyApplication extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        // StrictMode for debugging — disable in production
        StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder()
                .detectAll().penaltyLog().build();
        StrictMode.VmPolicy vmPolicy = new StrictMode.VmPolicy.Builder().detectAll().penaltyLog().build();
        StrictMode.setThreadPolicy(policy);
        StrictMode.setVmPolicy(vmPolicy);
    }
}

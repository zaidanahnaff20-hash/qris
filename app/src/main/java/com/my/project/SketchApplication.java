package com.my.project;

import android.app.Application;
import android.content.Context;

public class SketchApplication extends Application {

    private static Context mApplicationContext;

    public static Context getContext() {
        return mApplicationContext;
    }

    @Override
    public void onCreate() {
        mApplicationContext = getApplicationContext();

        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() {
            @Override
            public void uncaughtException(Thread thread, Throwable throwable) {
                android.content.Intent intent = new android.content.Intent(getApplicationContext(), DebugActivity.class);
                intent.setFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK | android.content.Intent.FLAG_ACTIVITY_CLEAR_TASK);
                intent.putExtra("error", android.util.Log.getStackTraceString(throwable));
                getApplicationContext().startActivity(intent);
                android.os.Process.killProcess(android.os.Process.myPid());
                System.exit(1);
            }
        });

        SketchLogger.startLogging();
        super.onCreate();
    }
}

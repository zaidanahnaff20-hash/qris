package com.my.project;

import android.content.Context;
import android.content.Intent;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class SketchLogger {

    private static volatile boolean isRunning = false;

    private static Thread loggerThread = new Thread(new Runnable() {
        @Override
        public void run() {
            isRunning = true;
            try {
                Process process = Runtime.getRuntime().exec("logcat -v brief");
                BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
                String line;
                while (isRunning && (line = reader.readLine()) != null) {
                    broadcastLog(line);
                }
            } catch (Exception e) {
                isRunning = false;
            }
        }
    });

    public static synchronized void startLogging() {
        if (!isRunning) {
            loggerThread.start();
        } else {
            broadcastLog("Logger already running");
        }
    }

    public static synchronized void stopLogging() {
        if (isRunning) {
            isRunning = false;
            broadcastLog("Stopping logger by user request.");
        } else {
            broadcastLog("Logger not running");
        }
    }

    public static void broadcastLog(String log) {
        Context context = SketchApplication.getContext();
        if (context != null) {
            Intent intent = new Intent();
            intent.setAction("pro.sketchware.ACTION_NEW_DEBUG_LOG");
            intent.putExtra("log", log);
            intent.putExtra("packageName", context.getPackageName());
            context.sendBroadcast(intent);
        }
    }
}

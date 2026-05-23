package com.my.project;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.GradientDrawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.view.Gravity;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import java.io.File;

public class SketchwareUtil {

    public static final int TOP = 1;
    public static final int CENTER = 2;
    public static final int BOTTOM = 3;

    public static void CustomToast(Context context, String message, int textColor, int textSize,
                                   int bgColor, int radius, int gravity) {
        Toast toast = Toast.makeText(context, message, Toast.LENGTH_SHORT);
        View toastView = toast.getView();
        if (toastView != null) {
            TextView textView = toastView.findViewById(android.R.id.message);
            textView.setTextSize(textSize);
            textView.setTextColor(textColor);
            textView.setGravity(Gravity.CENTER);

            GradientDrawable drawable = new GradientDrawable();
            drawable.setColor(bgColor);
            drawable.setCornerRadius(radius);
            toastView.setBackground(drawable);
            toastView.setPadding(15, 10, 15, 10);
        }

        switch (gravity) {
            case TOP:
                toast.setGravity(Gravity.TOP, 0, 150);
                break;
            case CENTER:
                toast.setGravity(Gravity.CENTER, 0, 0);
                break;
            case BOTTOM:
                toast.setGravity(Gravity.BOTTOM, 0, 150);
                break;
        }

        toast.show();
    }

    public static void showMessage(Context context, String message) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show();
    }

    public static boolean isConnected(Context context) {
        ConnectivityManager connectivityManager =
                (ConnectivityManager) context.getSystemService(Context.CONNECTIVITY_SERVICE);
        if (connectivityManager != null) {
            NetworkInfo networkInfo = connectivityManager.getActiveNetworkInfo();
            return networkInfo != null && networkInfo.isConnected();
        }
        return false;
    }

    public static void sortListMap(java.util.ArrayList<java.util.HashMap<String, Object>> listMap,
                                   final String key, final boolean isNumber, final boolean ascending) {
        java.util.Collections.sort(listMap, new java.util.Comparator<java.util.HashMap<String, Object>>() {
            @Override
            public int compare(java.util.HashMap<String, Object> a, java.util.HashMap<String, Object> b) {
                Object valA = a.get(key);
                Object valB = b.get(key);
                if (isNumber) {
                    double numA = Double.parseDouble(String.valueOf(valA));
                    double numB = Double.parseDouble(String.valueOf(valB));
                    return ascending ? Double.compare(numA, numB) : Double.compare(numB, numA);
                } else {
                    String strA = String.valueOf(valA);
                    String strB = String.valueOf(valB);
                    return ascending ? strA.compareTo(strB) : strB.compareTo(strA);
                }
            }
        });
    }

    public static void CropImage(Activity activity, String imagePath, int requestCode) {
        try {
            Intent intent = new Intent("com.android.camera.action.CROP");
            File file = new File(imagePath);
            Uri uri = Uri.fromFile(file);
            intent.setDataAndType(uri, "image/*");
            intent.putExtra("crop", "true");
            intent.putExtra("aspectX", 1);
            intent.putExtra("aspectY", 1);
            intent.putExtra("outputX", 280);
            intent.putExtra("outputY", 280);
            intent.putExtra("return-data", false);
            activity.startActivityForResult(intent, requestCode);
        } catch (android.content.ActivityNotFoundException e) {
            Toast.makeText(activity, "Your device doesn't support the crop action!", Toast.LENGTH_SHORT).show();
        }
    }
}

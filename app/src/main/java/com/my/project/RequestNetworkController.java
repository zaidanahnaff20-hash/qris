package com.my.project;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;

import java.io.IOException;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class RequestNetworkController {

    public static final String GET = "GET";
    public static final String POST = "POST";
    public static final String PUT = "PUT";
    public static final String DELETE = "DELETE";

    public static final int REQUEST_PARAM = 0;
    public static final int REQUEST_BODY = 1;

    private static final int SOCKET_TIMEOUT = 15000;
    private static final int READ_TIMEOUT = 25000;

    private static RequestNetworkController instance;

    public static synchronized RequestNetworkController getInstance() {
        if (instance == null) {
            instance = new RequestNetworkController();
        }
        return instance;
    }

    private OkHttpClient client;

    private OkHttpClient getClient() {
        if (client == null) {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            builder.connectTimeout(SOCKET_TIMEOUT, TimeUnit.MILLISECONDS);
            builder.readTimeout(READ_TIMEOUT, TimeUnit.MILLISECONDS);
            builder.writeTimeout(READ_TIMEOUT, TimeUnit.MILLISECONDS);
            client = builder.build();
        }
        return client;
    }

    public void execute(final RequestNetwork requestNetwork,
                        final String method,
                        final String url,
                        final String tag,
                        final RequestNetwork.RequestListener listener) {

        Request.Builder reqBuilder = new Request.Builder();
        reqBuilder.url(url);

        HashMap<String, Object> headers = requestNetwork.getHeaders();
        for (HashMap.Entry<String, Object> entry : headers.entrySet()) {
            reqBuilder.addHeader(entry.getKey(), String.valueOf(entry.getValue()));
        }

        HashMap<String, Object> params = requestNetwork.getParams();
        int requestType = requestNetwork.getRequestType();

        RequestBody requestBody = null;

        if (requestType == REQUEST_PARAM) {
            if (params.size() > 0) {
                FormBody.Builder formBuilder = new FormBody.Builder();
                for (HashMap.Entry<String, Object> entry : params.entrySet()) {
                    formBuilder.add(entry.getKey(), String.valueOf(entry.getValue()));
                }
                requestBody = formBuilder.build();
            }
        } else {
            MediaType mediaType = MediaType.parse("application/json; charset=utf-8");
            requestBody = RequestBody.create(mediaType, new com.google.gson.Gson().toJson(params));
        }

        switch (method) {
            case GET:
                reqBuilder.get();
                break;
            case POST:
                reqBuilder.post(requestBody != null ? requestBody : RequestBody.create(null, new byte[0]));
                break;
            case PUT:
                reqBuilder.put(requestBody != null ? requestBody : RequestBody.create(null, new byte[0]));
                break;
            case DELETE:
                reqBuilder.delete(requestBody);
                break;
        }

        getClient().newCall(reqBuilder.build()).enqueue(new Callback() {
            final Handler mainHandler = new Handler(Looper.getMainLooper());

            @Override
            public void onFailure(Call call, final IOException e) {
                mainHandler.post(new Runnable() {
                    @Override
                    public void run() {
                        listener.onErrorResponse(tag, e.getMessage());
                    }
                });
            }

            @Override
            public void onResponse(Call call, final Response response) throws IOException {
                final String responseBody = response.body() != null ? response.body().string() : "";
                final HashMap<String, Object> responseHeaders = new HashMap<>();
                for (String name : response.headers().names()) {
                    responseHeaders.put(name, response.header(name));
                }
                mainHandler.post(new Runnable() {
                    @Override
                    public void run() {
                        listener.onResponse(tag, responseBody, responseHeaders);
                    }
                });
            }
        });
    }
}

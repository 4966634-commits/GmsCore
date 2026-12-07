package com.oplus.aiunit.vision;

import com.customer.feedback.sdk.util.LogUtil;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/* loaded from: classes12.dex */
public class d7q {
    public static String a(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        sb.append(line);
                    } else {
                        try {
                            break;
                        } catch (Exception e) {
                        }
                    }
                } catch (Exception e2) {
                    LogUtil.e("BaseHelper", "exceptionInfo：" + e2);
                    try {
                        inputStream.close();
                    } catch (Exception e3) {
                        LogUtil.e("BaseHelper", "exceptionInfo：" + e3);
                    }
                }
            } finally {
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    LogUtil.e("BaseHelper", "exceptionInfo：" + e4);
                }
            }
        }
        return sb.toString();
    }
}

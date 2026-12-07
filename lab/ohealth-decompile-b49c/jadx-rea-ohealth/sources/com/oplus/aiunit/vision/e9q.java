package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.lifesense.plugin.ble.data.LSDeviceInfo;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Date;

@SuppressLint({"SimpleDateFormat", "NewApi"})
/* loaded from: classes7.dex */
public class e9q {
    public Context e;
    public HandlerThread f;
    public Handler g;
    public u8q h;
    public LSDeviceInfo i;
    public long j;
    public File k;
    public String l;
    public boolean m;
    public boolean n;
    public String o;
    public final int a = 7;
    public final String b = "lifesense/log";
    public final int c = 1;
    public final int d = 8;
    public int p = 0;

    /* JADX WARN: Removed duplicated region for block: B:4:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public e9q(Context context, LSDeviceInfo lSDeviceInfo, u8q u8qVar) {
        String absolutePath;
        this.h = u8qVar;
        this.o = u8qVar.d();
        if (u8qVar.a() == null) {
            absolutePath = j6q.b(this.e, "lifesense/log");
        } else {
            File file = new File(u8qVar.a());
            try {
                file.mkdirs();
            } catch (Exception unused) {
            }
            if (file.exists() && file.isDirectory()) {
                absolutePath = file.getAbsolutePath();
            }
        }
        this.l = absolutePath;
        this.m = false;
        this.i = lSDeviceInfo;
        this.e = context;
        this.j = 0L;
        HandlerThread handlerThread = new HandlerThread("BleReportHandler");
        this.f = handlerThread;
        handlerThread.start();
        this.g = new l9q(this, this.f.getLooper());
    }

    public static /* synthetic */ int k(e9q e9qVar) {
        int i = e9qVar.p;
        e9qVar.p = i + 1;
        return i;
    }

    @SuppressLint({"DefaultLocale"})
    public final String a(LSDeviceInfo lSDeviceInfo) {
        if (lSDeviceInfo == null || lSDeviceInfo.getBroadcastID() == null || lSDeviceInfo.getMacAddress() == null) {
            return "unknown";
        }
        String broadcastID = lSDeviceInfo.getBroadcastID();
        String string = new String(lSDeviceInfo.getMacAddress()).replace(":", "").toUpperCase().toString();
        return broadcastID.equalsIgnoreCase(string) ? broadcastID : string;
    }

    public void c() {
        Handler handler = this.g;
        if (handler == null || this.f == null) {
            return;
        }
        Message messageObtainMessage = handler.obtainMessage();
        messageObtainMessage.arg1 = 1;
        this.g.sendMessage(messageObtainMessage);
    }

    public synchronized void d(c5q c5qVar) {
        Handler handler = this.g;
        if (handler != null && this.f != null) {
            Message messageObtainMessage = handler.obtainMessage();
            messageObtainMessage.arg1 = 8;
            messageObtainMessage.obj = c5qVar;
            this.g.sendMessage(messageObtainMessage);
        }
    }

    public final synchronized void h(File file, String str) {
        if (file != null) {
            try {
            } catch (IOException unused) {
            } catch (Throwable th) {
                throw th;
            }
            if (file.isFile() && file.exists()) {
                String str2 = str + "\r\n";
                if (this.k == file && n5q.f(file.length(), str2.getBytes().length)) {
                    File file2 = new File(file.getParent(), n5q.d(file.getName()));
                    this.k = file2;
                    file2.createNewFile();
                    file = file2;
                }
                FileWriter fileWriter = new FileWriter(file, true);
                fileWriter.write(str2);
                fileWriter.close();
            }
        }
    }

    public final void i(String str) throws IOException {
        try {
            String strA = a(this.i);
            String strE = n5q.e(this.l, str, strA, this.h.f());
            n8q n8qVarA = n5q.a(new File(this.l), 7, str, strA);
            File file = n8qVarA.b;
            if (file != null) {
                strE = file.getPath();
            }
            File[] fileArr = n8qVarA.a;
            if (fileArr != null && fileArr.length > 0) {
                for (File file2 : fileArr) {
                    file2.delete();
                }
            }
            File file3 = new File(strE);
            this.k = file3;
            if (file3.exists()) {
                return;
            }
            this.k.createNewFile();
            h(this.k, "Debug Environment:");
            h(this.k, "SDK Version:v2.2.4 build8-OTA 20210129");
            h(this.k, d5q.w().toString());
        } catch (IOException unused) {
            System.err.println("sky failed to create log report file with path=" + this.k.getAbsolutePath());
        }
    }

    @SuppressLint({"NewApi"})
    public void l() {
        try {
            Handler handler = this.g;
            if (handler != null) {
                handler.getLooper().quitSafely();
                this.g = null;
            }
            HandlerThread handlerThread = this.f;
            if (handlerThread != null) {
                handlerThread.quitSafely();
                this.f = null;
            }
        } catch (Exception unused) {
        }
    }

    public final void m(c5q c5qVar) {
        this.m = true;
        this.j = System.currentTimeMillis();
        h(this.k, "\r\n\r\n");
        h(this.k, "Start Time:" + z5q.a.format(new Date(this.j)));
        h(this.k, "------------------------------------");
        h(this.k, o());
        h(this.k, new c5q(com.lifesense.plugin.ble.b.a.a.Measure_Devices, true, d5q.i(lbq.s().O()), null).b(this.n));
        h(this.k, new c5q(com.lifesense.plugin.ble.b.a.a.Check_Permission, true, s6q.a(this.e).b(), null).b(this.n));
        String strS = d5q.s(kaq.s().o0());
        if (!TextUtils.isEmpty(strS)) {
            h(this.k, new c5q(com.lifesense.plugin.ble.b.a.a.Device_Filter, true, strS, null).b(this.n));
        }
        h(this.k, new c5q(com.lifesense.plugin.ble.b.a.a.Scan_Message, true, kaq.s().t0(), null).b(this.n));
        h(this.k, new c5q(com.lifesense.plugin.ble.b.a.a.App_Message, true, vpa.u().t(), null).b(this.n));
        h(this.k, c5qVar.b(this.n));
    }

    public final String o() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("Time");
        stringBuffer.append("\t\t\t");
        stringBuffer.append("Event");
        stringBuffer.append("\t\t\t");
        stringBuffer.append("Status");
        stringBuffer.append("\t\t");
        stringBuffer.append("DataType");
        stringBuffer.append("\t");
        stringBuffer.append("Remark");
        stringBuffer.append("\t\t");
        stringBuffer.append("SourceData");
        return stringBuffer.toString();
    }
}

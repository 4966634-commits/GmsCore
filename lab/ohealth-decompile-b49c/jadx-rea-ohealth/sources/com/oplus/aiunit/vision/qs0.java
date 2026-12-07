package com.oplus.aiunit.vision;

import android.annotation.SuppressLint;
import android.media.AudioManager;
import android.media.AudioRecord;
import android.media.AudioRecordingConfiguration;
import androidx.media3.common.MimeTypes;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.wearable.linkservice.common.parcel.DeviceInfo;
import java.io.BufferedOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes11.dex */
public class qs0 {
    public static final String k = cp7.k();
    public static final String l = cp7.k();
    public volatile File a;
    public File b;
    public volatile boolean c;
    public d d;
    public c e;
    public long f;
    public int g;
    public AudioRecord h;
    public AudioManager i;
    public final AudioManager.AudioRecordingCallback j;

    public class a extends AudioManager.AudioRecordingCallback {
        public a() {
        }

        @Override // android.media.AudioManager.AudioRecordingCallback
        public void onRecordingConfigChanged(List<AudioRecordingConfiguration> list) {
            super.onRecordingConfigChanged(list);
            if (bwa.a(list)) {
                f2b.o("AudioRecordManager", "callback onRecordingConfigChanged configs is empty");
                return;
            }
            f2b.o("AudioRecordManager", "callback configs size----------:" + list.size());
            for (int i = 0; i < list.size(); i++) {
                AudioRecordingConfiguration audioRecordingConfiguration = list.get(i);
                f2b.o("AudioRecordManager", "callback clientSilenced:" + audioRecordingConfiguration.isClientSilenced());
                int clientAudioSource = audioRecordingConfiguration.getClientAudioSource();
                if (clientAudioSource == 1) {
                    f2b.o("AudioRecordManager", "callback audioSource MIC");
                } else if (clientAudioSource == 9) {
                    f2b.o("AudioRecordManager", "callback audioSource UNPROCESSED");
                } else {
                    f2b.o("AudioRecordManager", "callback audioSource default:" + clientAudioSource);
                }
                int clientAudioSessionId = audioRecordingConfiguration.getClientAudioSessionId();
                if (qs0.this.h != null) {
                    f2b.o("AudioRecordManager", "callback audioSessionId:" + qs0.this.h.getAudioSessionId() + "/clientSessionId:" + clientAudioSessionId);
                }
            }
        }
    }

    public static class b {
        public static final qs0 a = new qs0();
    }

    public class c extends k09 {
        public int i;

        @SuppressLint({"MissingPermission", "InlinedApi"})
        public c() {
            super("SleepRecord");
            this.i = 0;
        }

        /* JADX WARN: Not initialized variable reg: 7, insn: 0x0191: MOVE (r3 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]), block:B:45:0x0191 */
        /* JADX WARN: Removed duplicated region for block: B:102:0x01ea A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:115:0x01f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:141:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:143:? A[SYNTHETIC] */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() throws Throwable {
            RandomAccessFile randomAccessFile;
            RandomAccessFile randomAccessFile2;
            StringBuilder sb;
            Throwable th;
            Throwable th2;
            Throwable th3;
            RandomAccessFile randomAccessFile3;
            RandomAccessFile randomAccessFile4 = null;
            try {
                try {
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(qs0.this.b);
                        try {
                            try {
                                FileOutputStream fileOutputStream2 = new FileOutputStream(qs0.this.a);
                                try {
                                    try {
                                        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream2);
                                        try {
                                            try {
                                                DataOutputStream dataOutputStream = new DataOutputStream(bufferedOutputStream);
                                                try {
                                                    qs0.this.u(dataOutputStream, r7.g, DeviceInfo.GATT_CONNECT_SHORT_TIMEOUT, qs0.this.h.getChannelCount());
                                                    byte[] bArr = new byte[2048];
                                                    f2b.o("AudioRecordManager", "thread recording isInterrupted:" + isInterrupted());
                                                    while (true) {
                                                        if (!qs0.this.c || isInterrupted()) {
                                                            break;
                                                        }
                                                        int i = qs0.this.h.read(bArr, 0, 2048);
                                                        if (i > 0) {
                                                            fileOutputStream.write(bArr, 0, i);
                                                            fileOutputStream.flush();
                                                            dataOutputStream.write(bArr, 0, i);
                                                            dataOutputStream.flush();
                                                            if (this.i % 300 == 0) {
                                                                StringBuilder sb2 = new StringBuilder();
                                                                sb2.append(AbstractJsonLexerKt.BEGIN_LIST);
                                                                for (int i2 = 0; i2 < 20; i2++) {
                                                                    sb2.append((int) bArr[i2]);
                                                                    sb2.append(Consistents.SPLIT_DOS);
                                                                }
                                                                sb2.append(AbstractJsonLexerKt.END_LIST);
                                                                f2b.o("AudioRecordManager", "record array:" + ((Object) sb2));
                                                            }
                                                            this.i++;
                                                            short[] sArrC = sw4.c(bArr);
                                                            if (qs0.this.d != null && sArrC != null && qs0.this.c) {
                                                                qs0.this.d.a(sArrC);
                                                            }
                                                        } else {
                                                            f2b.o("AudioRecordManager", "record read error:" + i);
                                                            qs0.this.c = false;
                                                        }
                                                    }
                                                    qs0.this.h.stop();
                                                    qs0.this.h.release();
                                                    fileOutputStream.close();
                                                    dataOutputStream.close();
                                                    randomAccessFile3 = new RandomAccessFile(qs0.this.a, "rw");
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                }
                                                try {
                                                    qs0 qs0Var = qs0.this;
                                                    byte[] bArrL = qs0Var.l(qs0Var.b.length(), DeviceInfo.GATT_CONNECT_SHORT_TIMEOUT, qs0.this.h.getChannelCount());
                                                    randomAccessFile3.seek(0L);
                                                    randomAccessFile3.write(bArrL);
                                                    randomAccessFile3.close();
                                                    qs0.this.b.delete();
                                                    qs0.this.c = false;
                                                    qs0.this.h = null;
                                                    f2b.o("AudioRecordManager", "end recording");
                                                    dataOutputStream.close();
                                                    bufferedOutputStream.close();
                                                    fileOutputStream2.close();
                                                    fileOutputStream.close();
                                                    try {
                                                        randomAccessFile3.close();
                                                    } catch (Exception e) {
                                                        e = e;
                                                        sb = new StringBuilder();
                                                        sb.append("run error2:");
                                                        sb.append(e.getMessage());
                                                        f2b.o("AudioRecordManager", sb.toString());
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    Throwable th6 = th;
                                                    try {
                                                        dataOutputStream.close();
                                                        throw th6;
                                                    } catch (Throwable th7) {
                                                        th6.addSuppressed(th7);
                                                        throw th6;
                                                    }
                                                }
                                            } catch (Throwable th8) {
                                                th = th8;
                                                th3 = th;
                                                try {
                                                    bufferedOutputStream.close();
                                                    throw th3;
                                                } catch (Throwable th9) {
                                                    th3.addSuppressed(th9);
                                                    throw th3;
                                                }
                                            }
                                        } catch (Throwable th10) {
                                            th = th10;
                                            th3 = th;
                                            bufferedOutputStream.close();
                                            throw th3;
                                        }
                                    } catch (Throwable th11) {
                                        th = th11;
                                        th2 = th;
                                        try {
                                            fileOutputStream2.close();
                                            throw th2;
                                        } catch (Throwable th12) {
                                            th2.addSuppressed(th12);
                                            throw th2;
                                        }
                                    }
                                } catch (Throwable th13) {
                                    th = th13;
                                    th2 = th;
                                    fileOutputStream2.close();
                                    throw th2;
                                }
                            } catch (Throwable th14) {
                                th = th14;
                                th = th;
                                try {
                                    fileOutputStream.close();
                                    throw th;
                                } catch (Throwable th15) {
                                    th.addSuppressed(th15);
                                    throw th;
                                }
                            }
                        } catch (Throwable th16) {
                            th = th16;
                            th = th;
                            fileOutputStream.close();
                            throw th;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        f2b.o("AudioRecordManager", "run error:" + e.getMessage());
                        if (randomAccessFile4 == null) {
                            try {
                                randomAccessFile4.close();
                            } catch (Exception e3) {
                                e = e3;
                                sb = new StringBuilder();
                                sb.append("run error2:");
                                sb.append(e.getMessage());
                                f2b.o("AudioRecordManager", sb.toString());
                            }
                        }
                    }
                } catch (Throwable th17) {
                    th = th17;
                    randomAccessFile2 = randomAccessFile4;
                    Throwable th18 = th;
                    if (randomAccessFile2 != null) {
                        throw th18;
                    }
                    try {
                        randomAccessFile2.close();
                        throw th18;
                    } catch (Exception e4) {
                        f2b.o("AudioRecordManager", "run error2:" + e4.getMessage());
                        throw th18;
                    }
                }
            } catch (Exception e5) {
                e = e5;
                randomAccessFile4 = randomAccessFile;
                f2b.o("AudioRecordManager", "run error:" + e.getMessage());
                if (randomAccessFile4 == null) {
                }
            } catch (Throwable th19) {
                th = th19;
                Throwable th182 = th;
                if (randomAccessFile2 != null) {
                }
            }
        }
    }

    public interface d {
        void a(short[] sArr);
    }

    public static List<ir0> m(String str) {
        return cp7.i(k, str);
    }

    public static qs0 n() {
        return b.a;
    }

    public void k() {
        cp7.d(this.a);
    }

    public final byte[] l(long j, long j2, int i) {
        long j3 = j + 36;
        long j4 = 2 * j2 * i;
        return new byte[]{82, 73, 70, 70, (byte) (j3 & 255), (byte) ((j3 >> 8) & 255), (byte) ((j3 >> 16) & 255), (byte) ((j3 >> 24) & 255), 87, 65, 86, 69, 102, 109, 116, 32, 16, 0, 0, 0, 1, 0, (byte) i, 0, (byte) (j2 & 255), (byte) ((j2 >> 8) & 255), (byte) ((j2 >> 16) & 255), (byte) ((j2 >> 24) & 255), (byte) (j4 & 255), (byte) ((j4 >> 8) & 255), (byte) ((j4 >> 16) & 255), (byte) ((j4 >> 24) & 255), (byte) (i * 2), 0, 16, 0, 100, 97, 116, 97, (byte) (j & 255), (byte) ((j >> 8) & 255), (byte) ((j >> 16) & 255), (byte) ((j >> 24) & 255)};
    }

    public long o() {
        return this.f;
    }

    @SuppressLint({"MissingPermission"})
    public final void p() {
        this.g = AudioRecord.getMinBufferSize(8000, 16, 2) * 10;
        if (vx5.a()) {
            this.h = new AudioRecord(9, 8000, 16, 2, this.g);
        } else {
            this.h = new AudioRecord(1, 8000, 16, 2, this.g);
        }
        f2b.o("AudioRecordManager", "recordingState1:" + this.h.getRecordingState());
        AudioManager audioManager = (AudioManager) jf8.a().getSystemService(MimeTypes.BASE_TYPE_AUDIO);
        this.i = audioManager;
        audioManager.registerAudioRecordingCallback(this.j, null);
    }

    public boolean q() {
        return this.c;
    }

    public void r(d dVar) {
        this.d = dVar;
    }

    public boolean s() throws IllegalStateException {
        f2b.o("AudioRecordManager", "startRecord");
        if (this.c) {
            f2b.o("AudioRecordManager", "Unable to start recording, current status is isRecording");
            return false;
        }
        String str = k;
        File file = new File(str);
        if (!file.exists()) {
            file.mkdirs();
        }
        try {
            this.b = File.createTempFile("recording" + System.currentTimeMillis() + "-", ".pcm", new File(l));
            this.a = new File(str + File.separator + "r" + new SimpleDateFormat("yyMMdd_HHmmss", Locale.CHINA).format(new Date()) + ".wav");
            StringBuilder sb = new StringBuilder();
            sb.append("wav path:");
            sb.append(this.a.getAbsolutePath());
            f2b.o("AudioRecordManager", sb.toString());
            c cVar = this.e;
            if (cVar != null) {
                cVar.interrupt();
                this.e = null;
            }
            this.f = System.currentTimeMillis();
            p();
            this.h.startRecording();
            if (this.h.getRecordingState() == 3) {
                this.c = true;
                c cVar2 = new c();
                this.e = cVar2;
                cVar2.start();
                return true;
            }
            this.c = false;
            f2b.o("AudioRecordManager", "recording state error:" + this.h.getRecordingState());
            return false;
        } catch (Exception e) {
            f2b.h("AudioRecordManager", "startRecord exception: ", e);
            return false;
        }
    }

    public void t() {
        f2b.o("AudioRecordManager", "stopRecord");
        this.c = false;
        c cVar = this.e;
        if (cVar != null) {
            cVar.interrupt();
            this.e = null;
        }
        this.i.unregisterAudioRecordingCallback(this.j);
    }

    public final void u(OutputStream outputStream, long j, long j2, int i) throws IOException {
        byte[] bArrL = l(j, j2, i);
        outputStream.write(bArrL, 0, bArrL.length);
    }

    public qs0() {
        this.a = null;
        this.b = null;
        this.c = false;
        this.j = new a();
    }
}

package com.heytap.accessory.transport.control;

import androidx.annotation.NonNull;
import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import com.heytap.accessory.bean.TrafficControlConfig;
import com.heytap.accessory.bean.TrafficReport;
import com.heytap.sporthealth.blib.Consistents;
import java.util.Locale;

/* loaded from: classes8.dex */
public class e {
    public boolean a;
    public TrafficReport b;
    public int c;
    public final long d;
    public final a e = new a();
    public volatile long f;
    public final int g;
    public final long h;
    public final int i;
    public final int j;

    public static class a {
        public boolean a;

        public boolean a() {
            return this.a;
        }

        public void b() {
            this.a = true;
        }

        public void c() {
            this.a = false;
        }
    }

    public e(long j, int i, int i2, @NonNull TrafficControlConfig trafficControlConfig) {
        this.h = j;
        this.i = i;
        this.g = i2;
        long maxWindowSize = trafficControlConfig.getMaxWindowSize();
        this.d = maxWindowSize;
        this.a = trafficControlConfig.isEnable();
        int handleMsgTime = trafficControlConfig.getHandleMsgTime();
        this.j = handleMsgTime;
        int strategy = trafficControlConfig.getStrategy();
        if (!this.a) {
            this.c = -1;
        } else if (strategy == -1 || strategy == 1 || strategy == 2) {
            this.c = strategy;
        } else {
            if (maxWindowSize < SilenceSkippingAudioProcessor.DEFAULT_MINIMUM_SILENCE_DURATION_US) {
                this.c = 2;
            } else {
                this.c = 1;
            }
            com.heytap.accessory.base.logging.a.a("Sender - TCTrack", "autoStrategy convert to:" + this.c);
        }
        com.heytap.accessory.base.logging.a.c("Sender - TCTrack", "[receive init] maxWindowSize: " + maxWindowSize + "; accId: " + j + "; channelId: " + i + "; transId: " + i2 + "; mockSleepTime: " + handleMsgTime + "; flag: " + strategy + "; the final flag is " + this.c);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x015a A[Catch: all -> 0x0105, TryCatch #0 {, blocks: (B:22:0x00f7, B:24:0x00ff, B:30:0x0112, B:32:0x015a, B:36:0x016d, B:50:0x0198, B:51:0x019d, B:39:0x0176, B:41:0x0180, B:42:0x0182, B:43:0x0184, B:45:0x018e, B:46:0x0191, B:47:0x0193, B:34:0x0162, B:35:0x0168, B:29:0x0109), top: B:57:0x00f7, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0176 A[Catch: all -> 0x0105, TryCatch #0 {, blocks: (B:22:0x00f7, B:24:0x00ff, B:30:0x0112, B:32:0x015a, B:36:0x016d, B:50:0x0198, B:51:0x019d, B:39:0x0176, B:41:0x0180, B:42:0x0182, B:43:0x0184, B:45:0x018e, B:46:0x0191, B:47:0x0193, B:34:0x0162, B:35:0x0168, B:29:0x0109), top: B:57:0x00f7, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0197  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(b bVar) {
        int i;
        long j;
        long j2;
        long j3;
        if (bVar == null) {
            com.heytap.accessory.base.logging.a.e("Sender - TCTrack", "[receive tc request] request is null. ignore tc request.");
            return;
        }
        if (!this.a || (i = this.c) == -1) {
            com.heytap.accessory.base.logging.a.a("Sender - TCTrack", "[receive tc request] ignore. tcEnable: " + this.a + ", flag: " + this.c);
            return;
        }
        if (i != 2) {
            com.heytap.accessory.base.logging.a.a("Sender - TCTrack", "[receive tc request] convert flag from " + this.c + " to 2");
            this.c = 2;
        }
        long j4 = this.d;
        if (j4 <= 0) {
            com.heytap.accessory.base.logging.a.e("Sender - TCTrack", "[receive tc request] mMaxWindowSize(" + this.d + ") not set. ignore tc request., transId: " + this.g + "; accId&channelId: " + this.h + Consistents.CONTACT_DOS + this.i);
            return;
        }
        TrafficReport trafficReport = new TrafficReport(j4, j4 - bVar.c());
        if (this.b == null) {
            this.b = new TrafficReport(this.d, 0L);
        }
        long usedSize = this.b.getUsedSize();
        long usedSize2 = trafficReport.getUsedSize();
        int delayTime = this.b.getDelayTime();
        com.heytap.accessory.base.logging.a.c("Sender - TCTrack", "[receive tc request], currPool: " + this.f + ", max: " + trafficReport.getMaxWindowSize() + ", tcSize: " + bVar.c() + ", transId: " + this.g + "; accId&channelId: " + this.h + Consistents.SPLIT_DOS + this.i + "; ");
        synchronized (this.e) {
            try {
            } catch (Exception e) {
                com.heytap.accessory.base.logging.a.e("Sender - TCTrack", e.toString());
            }
            if (this.e.a()) {
                this.e.notify();
                this.f = Math.max(0L, this.f - trafficReport.getLeftWindowSize());
                com.heytap.accessory.base.logging.a.a("Sender - TCTrack", "put sender pool, accId&channelId: " + this.h + Consistents.SPLIT_DOS + this.i + ", transId: " + this.g + ", newPool: " + this.f);
                j = usedSize2 - usedSize;
                if (j <= 0) {
                    trafficReport.setTendency(TrafficReport.Tendency.INCREASING);
                } else if (j == 0) {
                    trafficReport.setTendency(TrafficReport.Tendency.STABLE);
                } else {
                    trafficReport.setTendency(TrafficReport.Tendency.DECREASING);
                }
                if (trafficReport.getTendency() == TrafficReport.Tendency.STABLE) {
                    long j5 = 10;
                    if (trafficReport.getTendency() == TrafficReport.Tendency.DECREASING) {
                        j3 = delayTime - 10;
                    } else {
                        if (this.b.getTendency() == TrafficReport.Tendency.INCREASING) {
                            j2 = delayTime;
                            j5 = 20;
                        } else {
                            j2 = delayTime;
                        }
                        j3 = j2 + j5;
                    }
                    delayTime = (int) j3;
                }
                if (delayTime < 0) {
                    delayTime = 0;
                }
                trafficReport.setDelayTime(delayTime);
                this.b = trafficReport;
            } else {
                this.f = Math.max(0L, this.f - trafficReport.getLeftWindowSize());
                com.heytap.accessory.base.logging.a.a("Sender - TCTrack", "put sender pool, accId&channelId: " + this.h + Consistents.SPLIT_DOS + this.i + ", transId: " + this.g + ", newPool: " + this.f);
                j = usedSize2 - usedSize;
                if (j <= 0) {
                }
                if (trafficReport.getTendency() == TrafficReport.Tendency.STABLE) {
                }
                if (delayTime < 0) {
                }
                trafficReport.setDelayTime(delayTime);
                this.b = trafficReport;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.String] */
    public void b(int i) {
        if (this.a && this.c == 2) {
            if (this.d <= 0) {
                c.a("Sender - TCTrack", "[send data, ignore tc] maxWindowSize is illegal:" + this.d + ", ignore tc check");
                return;
            }
            synchronized (this.e) {
                this.f += i;
                c.a("Sender - TCTrack", "[send data (tc)], pool: " + this.f + ", mMaxWindowSize: " + this.d + ", percent:" + String.format(Locale.CHINA, "%.2f", Float.valueOf((this.f / this.d) * 100.0f)) + "% single msg length:" + i + ", transId: " + this.g + "; accId&channelId: " + this.h + Consistents.SPLIT_DOS + this.i);
                if (this.f > this.d) {
                    c.c("Sender - TCTrack", "[send data][tc locker], pool is full, lock sender, transId: " + this.g + "; accId&channelId: " + this.h + Consistents.SPLIT_DOS + this.i);
                    try {
                        try {
                            this.e.b();
                            this.e.wait(60000L);
                            this.e.c();
                            this = "[tc locker], release sender, transId: " + this.g + "; accId&channelId: " + this.h + Consistents.SPLIT_DOS + this.i;
                        } catch (Throwable th) {
                            this.e.c();
                            c.b("Sender - TCTrack", "[tc locker], release sender, transId: " + this.g + "; accId&channelId: " + this.h + Consistents.SPLIT_DOS + this.i);
                            throw th;
                        }
                    } catch (InterruptedException e) {
                        com.heytap.accessory.base.logging.a.b("Sender - TCTrack", e);
                        this.e.c();
                        this = "[tc locker], release sender, transId: " + this.g + "; accId&channelId: " + this.h + Consistents.SPLIT_DOS + this.i;
                    }
                    c.b("Sender - TCTrack", (String) this);
                }
            }
        }
    }

    public void a() {
        com.heytap.accessory.base.logging.a.a("Sender - TCTrack", "[cleanup tc cache], transId: " + this.g + "; accId&channelId: " + this.h + Consistents.SPLIT_DOS + this.i);
        synchronized (this.e) {
            try {
                if (this.e.a()) {
                    this.e.notify();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int a(int i) {
        if (!this.a || this.c == -1) {
            com.heytap.accessory.base.logging.a.a("Sender - TCTrack", "calculatePackageLength, tc disable, use suggestion:" + i);
            return i;
        }
        if (this.d <= 0) {
            com.heytap.accessory.base.logging.a.e("Sender - TCTrack", "calculatePackageLength exception, mMaxWindowSize: " + this.d + ", key: " + this.h + Consistents.SPLIT_DOS + this.i + ", suggestPackageLength: " + i);
            return i;
        }
        com.heytap.accessory.base.logging.a.a("Sender - TCTrack", "calculatePackageLength, suggestPackageLength:" + i + ", mMaxWindowSize:" + this.d);
        return (int) Math.min(i, this.d);
    }
}

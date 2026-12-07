package com.heytap.device.data.sporthealth.receive;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.health.base.task.ThreadUtils;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001a2\u00020\u0001:\u0004\u001a\u000f\u000b\u0011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/heytap/device/data/sporthealth/receive/r;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lcom/heytap/device/data/sporthealth/receive/r$d;", "callback", "", "duration", "", "c", "(Lcom/heytap/device/data/sporthealth/receive/r$d;I)V", "e", "()V", "b", "(Lcom/heytap/device/data/sporthealth/receive/r$d;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Ljava/lang/Object;", "resultTaskId", "Lcom/heytap/device/data/sporthealth/receive/r$a;", "Lcom/heytap/device/data/sporthealth/receive/r$a;", "gyroTask", "d", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class r {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public Object resultTaskId;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public a gyroTask;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\b&\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u0002H&¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0013R\"\u0010\u001b\u001a\u00020\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/heytap/device/data/sporthealth/receive/r$a;", "Landroid/hardware/SensorEventListener;", "", "sensorType", "<init>", "(I)V", "", "c", "()V", "Landroid/hardware/Sensor;", "sensor", "accuracy", "onAccuracyChanged", "(Landroid/hardware/Sensor;I)V", "b", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "I", "Landroid/hardware/SensorManager;", "Landroid/hardware/SensorManager;", "sensorManager", "", "J", "getRegisterSensorTime", "()J", "setRegisterSensorTime", "(J)V", "registerSensorTime", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static abstract class a implements SensorEventListener {

        /* renamed from: a, reason: from kotlin metadata */
        public final int sensorType;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final SensorManager sensorManager;

        /* renamed from: c, reason: from kotlin metadata */
        public long registerSensorTime;

        public a(int i) {
            this.sensorType = i;
            Object systemService = jf8.a().getSystemService("sensor");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
            this.sensorManager = (SensorManager) systemService;
        }

        public abstract int a();

        public final void b() {
            this.sensorManager.unregisterListener(this);
        }

        public final void c() {
            Sensor defaultSensor = this.sensorManager.getDefaultSensor(this.sensorType);
            if (defaultSensor != null) {
                this.registerSensorTime = System.currentTimeMillis();
                this.sensorManager.registerListener(this, defaultSensor, 3);
            }
        }

        @Override // android.hardware.SensorEventListener
        public void onAccuracyChanged(@Nullable Sensor sensor, int accuracy) {
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0016\u0010\u000f\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/heytap/device/data/sporthealth/receive/r$c;", "Lcom/heytap/device/data/sporthealth/receive/r$a;", "<init>", "()V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()I", "Landroid/hardware/SensorEvent;", "sensorEvent", "", "onSensorChanged", "(Landroid/hardware/SensorEvent;)V", "", "d", "J", "phoneLastMoveTime", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class c extends a {

        /* renamed from: d, reason: from kotlin metadata */
        public long phoneLastMoveTime;

        public c() {
            super(4);
        }

        @Override // com.heytap.device.data.sporthealth.receive.r.a
        public int a() {
            return this.phoneLastMoveTime != 0 ? 1 : 0;
        }

        @Override // android.hardware.SensorEventListener
        public void onSensorChanged(@Nullable SensorEvent sensorEvent) {
            Sensor sensor;
            if (sensorEvent == null || (sensor = sensorEvent.sensor) == null || sensor.getType() != 4) {
                return;
            }
            float[] fArr = sensorEvent.values;
            float f = fArr[0];
            if (f <= 0.5f && f >= -0.5d) {
                float f2 = fArr[1];
                if (f2 <= 0.5f && f2 >= -0.5d) {
                    float f3 = fArr[2];
                    if (f3 <= 0.5f && f3 >= -0.5d) {
                        return;
                    }
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.phoneLastMoveTime = jCurrentTimeMillis;
            f2b.o("MotionCheck", "GyroSensor => phone is moving at=" + jCurrentTimeMillis);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/heytap/device/data/sporthealth/receive/r$d;", "", "", "state", "", "onResult", "(I)V", "device_data_sync_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface d {
        void onResult(int state);
    }

    public r(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    public static final void d(r rVar, d dVar) {
        rVar.b(dVar);
    }

    public final void b(d callback) {
        int iA;
        a aVar = this.gyroTask;
        if (aVar != null) {
            Intrinsics.checkNotNull(aVar);
            iA = aVar.a();
            f2b.o("MotionCheck", "Gyro state=" + iA);
            a aVar2 = this.gyroTask;
            if (aVar2 != null) {
                aVar2.b();
            }
            this.gyroTask = null;
        } else {
            iA = 2;
        }
        callback.onResult(iA);
    }

    public final void c(@NotNull final d callback, int duration) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        e();
        f2b.c("MotionCheck", "start motion check");
        c cVar = new c();
        this.gyroTask = cVar;
        cVar.c();
        this.resultTaskId = ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.ofe
            @Override // java.lang.Runnable
            public final void run() {
                com.heytap.device.data.sporthealth.receive.r.d(this.i, callback);
            }
        }, duration * 1000);
    }

    public final void e() {
        Object obj = this.resultTaskId;
        if (obj != null) {
            ThreadUtils.removeTask(obj);
        }
        a aVar = this.gyroTask;
        if (aVar != null) {
            aVar.b();
        }
        this.resultTaskId = null;
        this.gyroTask = null;
    }
}

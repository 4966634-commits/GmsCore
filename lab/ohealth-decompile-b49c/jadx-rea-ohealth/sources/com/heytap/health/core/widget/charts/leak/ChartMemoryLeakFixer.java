package com.heytap.health.core.widget.charts.leak;

import com.github.mikephil.charting.jobs.AnimatedMoveViewJob;
import com.github.mikephil.charting.jobs.AnimatedZoomJob;
import com.github.mikephil.charting.jobs.MoveViewJob;
import com.github.mikephil.charting.jobs.ZoomJob;
import com.github.mikephil.charting.utils.ObjectPool;
import com.oplus.aiunit.vision.f2b;
import java.lang.reflect.Field;

/* loaded from: classes10.dex */
public class ChartMemoryLeakFixer {
    private static final String TAG = "ChartMemoryLeakFixer";

    private static void fixAnimatedMoveViewJobLeak() throws Exception {
        Field declaredField = AnimatedMoveViewJob.class.getDeclaredField("pool");
        declaredField.setAccessible(true);
        ObjectPool objectPoolCreate = ObjectPool.create(2, new AnimatedMoveViewJob(null, 0.0f, 0.0f, null, null, 0.0f, 0.0f, 0L));
        objectPoolCreate.setReplenishPercentage(0.5f);
        declaredField.set(null, objectPoolCreate);
    }

    private static void fixAnimatedZoomJobLeak() throws Exception {
        Field declaredField = AnimatedZoomJob.class.getDeclaredField("pool");
        declaredField.setAccessible(true);
        ObjectPool objectPoolCreate = ObjectPool.create(2, new AnimatedZoomJob(null, null, null, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L));
        objectPoolCreate.setReplenishPercentage(0.5f);
        declaredField.set(null, objectPoolCreate);
    }

    private static void fixMoveViewJobLeak() throws Exception {
        Field declaredField = MoveViewJob.class.getDeclaredField("pool");
        declaredField.setAccessible(true);
        ObjectPool objectPoolCreate = ObjectPool.create(2, new MoveViewJob(null, 0.0f, 0.0f, null, null));
        objectPoolCreate.setReplenishPercentage(0.5f);
        declaredField.set(null, objectPoolCreate);
    }

    private static void fixZoomJobLeak() throws Exception {
        Field declaredField = ZoomJob.class.getDeclaredField("pool");
        declaredField.setAccessible(true);
        ObjectPool objectPoolCreate = ObjectPool.create(2, new ZoomJob(null, 0.0f, 0.0f, 0.0f, 0.0f, null, null, null));
        objectPoolCreate.setReplenishPercentage(0.5f);
        declaredField.set(null, objectPoolCreate);
    }

    public static void resetViewJobPool() {
        try {
            fixMoveViewJobLeak();
        } catch (Exception e) {
            f2b.b("ChartMemoryLeakFixerfixMoveViewJobLeak: " + e.toString());
        }
        try {
            fixZoomJobLeak();
        } catch (Exception e2) {
            f2b.b("ChartMemoryLeakFixerfixZoomJobLeak: " + e2.toString());
        }
        try {
            fixAnimatedMoveViewJobLeak();
        } catch (Exception e3) {
            f2b.b("ChartMemoryLeakFixerfixAnimatedMoveViewJobLeak: " + e3.toString());
        }
        try {
            fixAnimatedZoomJobLeak();
        } catch (Exception e4) {
            f2b.b("ChartMemoryLeakFixerfixAnimatedZoomJobLeak: " + e4.toString());
        }
    }
}

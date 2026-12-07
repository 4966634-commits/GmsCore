package com.oplus.aiunit.vision;

import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.fitness.data.DataType;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class crq {

    @VisibleForTesting
    public static final Map<DataType, DataType> a;

    static {
        HashMap map = new HashMap();
        map.put(DataType.TYPE_ACTIVITY_SEGMENT, DataType.AGGREGATE_ACTIVITY_SUMMARY);
        map.put(uv8.e, uv8.o);
        map.put(DataType.TYPE_BASAL_METABOLIC_RATE, DataType.AGGREGATE_BASAL_METABOLIC_RATE_SUMMARY);
        map.put(uv8.b, uv8.l);
        map.put(uv8.a, uv8.k);
        map.put(DataType.TYPE_BODY_FAT_PERCENTAGE, DataType.AGGREGATE_BODY_FAT_PERCENTAGE_SUMMARY);
        map.put(uv8.d, uv8.n);
        map.put(DataType.TYPE_CALORIES_EXPENDED, DataType.AGGREGATE_CALORIES_EXPENDED);
        DataType dataType = uv8.f;
        map.put(dataType, dataType);
        DataType dataType2 = uv8.g;
        map.put(dataType2, dataType2);
        map.put(DataType.TYPE_DISTANCE_DELTA, DataType.AGGREGATE_DISTANCE_DELTA);
        map.put(DataType.TYPE_HEART_POINTS, DataType.AGGREGATE_HEART_POINTS);
        map.put(DataType.TYPE_HEART_RATE_BPM, DataType.AGGREGATE_HEART_RATE_SUMMARY);
        map.put(DataType.TYPE_HEIGHT, DataType.AGGREGATE_HEIGHT_SUMMARY);
        map.put(DataType.TYPE_HYDRATION, DataType.AGGREGATE_HYDRATION);
        map.put(DataType.TYPE_LOCATION_SAMPLE, DataType.AGGREGATE_LOCATION_BOUNDING_BOX);
        DataType dataType3 = uv8.h;
        map.put(dataType3, dataType3);
        map.put(DataType.TYPE_MOVE_MINUTES, DataType.AGGREGATE_MOVE_MINUTES);
        map.put(DataType.TYPE_NUTRITION, DataType.AGGREGATE_NUTRITION_SUMMARY);
        DataType dataType4 = uv8.i;
        map.put(dataType4, dataType4);
        map.put(uv8.c, uv8.m);
        map.put(DataType.TYPE_POWER_SAMPLE, DataType.AGGREGATE_POWER_SUMMARY);
        map.put(DataType.TYPE_SPEED, DataType.AGGREGATE_SPEED_SUMMARY);
        map.put(DataType.TYPE_STEP_COUNT_DELTA, DataType.AGGREGATE_STEP_COUNT_DELTA);
        DataType dataType5 = uv8.j;
        map.put(dataType5, dataType5);
        map.put(DataType.TYPE_WEIGHT, DataType.AGGREGATE_WEIGHT_SUMMARY);
        a = Collections.unmodifiableMap(map);
    }
}

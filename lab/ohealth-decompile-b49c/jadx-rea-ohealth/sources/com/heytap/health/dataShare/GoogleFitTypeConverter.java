package com.heytap.health.dataShare;

import com.heytap.health.dataShare.GoogleFitAuthHandler;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes10.dex */
public final class GoogleFitTypeConverter {
    private static final Map<Integer, List<GoogleFitAuthHandler.TransportDataType>> map;

    static {
        HashMap map2 = new HashMap();
        map = map2;
        map2.put(1001, Arrays.asList(GoogleFitAuthHandler.TransportDataType.STEP, GoogleFitAuthHandler.TransportDataType.CALORIES));
        map2.put(1008, Collections.singletonList(GoogleFitAuthHandler.TransportDataType.HEART_RATE));
        map2.put(1010, Collections.singletonList(GoogleFitAuthHandler.TransportDataType.SLEEP));
    }

    public static List<GoogleFitAuthHandler.TransportDataType> getOrDefault(int i) {
        Map<Integer, List<GoogleFitAuthHandler.TransportDataType>> map2 = map;
        return map2.containsKey(Integer.valueOf(i)) ? map2.get(Integer.valueOf(i)) : new ArrayList();
    }
}

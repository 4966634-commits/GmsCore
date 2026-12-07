package com.oplus.aiunit.vision;

import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

/* loaded from: classes8.dex */
public class n1e {
    public static Gson a = new GsonBuilder().addSerializationExclusionStrategy(new a()).create();

    public class a implements ExclusionStrategy {
        @Override // com.google.gson.ExclusionStrategy
        public boolean shouldSkipClass(Class<?> cls) {
            return false;
        }

        @Override // com.google.gson.ExclusionStrategy
        public boolean shouldSkipField(FieldAttributes fieldAttributes) {
            String name = fieldAttributes.getName();
            return "memoizedSerializedSize".equals(name) || "unknownFields".equals(name) || "memoizedHashCode".equals(name) || "byteIcon_".equals(name) || "icon_".equals(name) || "stateMemoizedSerializedSize".equals(name);
        }
    }

    public static String a(Object obj) {
        return a.toJson(obj);
    }
}

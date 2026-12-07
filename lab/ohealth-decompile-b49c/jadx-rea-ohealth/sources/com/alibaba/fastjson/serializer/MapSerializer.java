package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/* loaded from: classes9.dex */
public class MapSerializer extends SerializeFilterable implements ObjectSerializer {
    public static MapSerializer instance = new MapSerializer();
    private static final int NON_STRINGKEY_AS_STRING = SerializerFeature.of(new SerializerFeature[]{SerializerFeature.BrowserCompatible, SerializerFeature.WriteNonStringKeyAsString, SerializerFeature.BrowserSecure});

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0150 A[Catch: all -> 0x0055, TryCatch #0 {all -> 0x0055, blocks: (B:28:0x0051, B:31:0x0058, B:33:0x0064, B:42:0x007f, B:44:0x0090, B:45:0x009c, B:47:0x00a2, B:49:0x00b4, B:52:0x00bc, B:55:0x00c1, B:57:0x00cb, B:59:0x00cf, B:62:0x00de, B:65:0x00e8, B:67:0x00ec, B:70:0x00f4, B:73:0x00f9, B:75:0x0103, B:77:0x0107, B:80:0x0112, B:83:0x011c, B:85:0x0120, B:88:0x0128, B:91:0x012d, B:93:0x0137, B:95:0x013b, B:98:0x0146, B:101:0x0150, B:103:0x0154, B:106:0x015c, B:109:0x0161, B:111:0x016b, B:113:0x016f, B:116:0x017b, B:119:0x0186, B:121:0x018a, B:124:0x0192, B:127:0x0197, B:129:0x01a1, B:131:0x01a5, B:132:0x01ae, B:133:0x01b4, B:135:0x01b8, B:138:0x01c0, B:141:0x01c5, B:143:0x01cf, B:145:0x01d3, B:146:0x01dc, B:165:0x0225, B:168:0x0237, B:170:0x023d, B:172:0x0242, B:173:0x0245, B:175:0x024d, B:176:0x0250, B:189:0x027f, B:190:0x028b, B:192:0x0291, B:193:0x0296, B:199:0x02a8, B:201:0x02b3, B:207:0x02cb, B:178:0x0256, B:179:0x0259, B:181:0x0261, B:186:0x0275, B:187:0x0278, B:183:0x0269, B:185:0x026d, B:163:0x021e, B:39:0x0078), top: B:220:0x0051 }] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0021 A[PHI: r2
  0x0021: PHI (r2v26 java.util.Map<java.lang.String, java.lang.Object>) = 
  (r2v2 java.util.Map<java.lang.String, java.lang.Object>)
  (r2v2 java.util.Map<java.lang.String, java.lang.Object>)
  (r2v2 java.util.Map<java.lang.String, java.lang.Object>)
  (r2v1 java.util.Map<java.lang.String, java.lang.Object>)
 binds: [B:16:0x002f, B:18:0x0033, B:219:0x0021, B:9:0x001e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:244:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a2 A[Catch: all -> 0x0055, TryCatch #0 {all -> 0x0055, blocks: (B:28:0x0051, B:31:0x0058, B:33:0x0064, B:42:0x007f, B:44:0x0090, B:45:0x009c, B:47:0x00a2, B:49:0x00b4, B:52:0x00bc, B:55:0x00c1, B:57:0x00cb, B:59:0x00cf, B:62:0x00de, B:65:0x00e8, B:67:0x00ec, B:70:0x00f4, B:73:0x00f9, B:75:0x0103, B:77:0x0107, B:80:0x0112, B:83:0x011c, B:85:0x0120, B:88:0x0128, B:91:0x012d, B:93:0x0137, B:95:0x013b, B:98:0x0146, B:101:0x0150, B:103:0x0154, B:106:0x015c, B:109:0x0161, B:111:0x016b, B:113:0x016f, B:116:0x017b, B:119:0x0186, B:121:0x018a, B:124:0x0192, B:127:0x0197, B:129:0x01a1, B:131:0x01a5, B:132:0x01ae, B:133:0x01b4, B:135:0x01b8, B:138:0x01c0, B:141:0x01c5, B:143:0x01cf, B:145:0x01d3, B:146:0x01dc, B:165:0x0225, B:168:0x0237, B:170:0x023d, B:172:0x0242, B:173:0x0245, B:175:0x024d, B:176:0x0250, B:189:0x027f, B:190:0x028b, B:192:0x0291, B:193:0x0296, B:199:0x02a8, B:201:0x02b3, B:207:0x02cb, B:178:0x0256, B:179:0x0259, B:181:0x0261, B:186:0x0275, B:187:0x0278, B:183:0x0269, B:185:0x026d, B:163:0x021e, B:39:0x0078), top: B:220:0x0051 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e8 A[Catch: all -> 0x0055, TryCatch #0 {all -> 0x0055, blocks: (B:28:0x0051, B:31:0x0058, B:33:0x0064, B:42:0x007f, B:44:0x0090, B:45:0x009c, B:47:0x00a2, B:49:0x00b4, B:52:0x00bc, B:55:0x00c1, B:57:0x00cb, B:59:0x00cf, B:62:0x00de, B:65:0x00e8, B:67:0x00ec, B:70:0x00f4, B:73:0x00f9, B:75:0x0103, B:77:0x0107, B:80:0x0112, B:83:0x011c, B:85:0x0120, B:88:0x0128, B:91:0x012d, B:93:0x0137, B:95:0x013b, B:98:0x0146, B:101:0x0150, B:103:0x0154, B:106:0x015c, B:109:0x0161, B:111:0x016b, B:113:0x016f, B:116:0x017b, B:119:0x0186, B:121:0x018a, B:124:0x0192, B:127:0x0197, B:129:0x01a1, B:131:0x01a5, B:132:0x01ae, B:133:0x01b4, B:135:0x01b8, B:138:0x01c0, B:141:0x01c5, B:143:0x01cf, B:145:0x01d3, B:146:0x01dc, B:165:0x0225, B:168:0x0237, B:170:0x023d, B:172:0x0242, B:173:0x0245, B:175:0x024d, B:176:0x0250, B:189:0x027f, B:190:0x028b, B:192:0x0291, B:193:0x0296, B:199:0x02a8, B:201:0x02b3, B:207:0x02cb, B:178:0x0256, B:179:0x0259, B:181:0x0261, B:186:0x0275, B:187:0x0278, B:183:0x0269, B:185:0x026d, B:163:0x021e, B:39:0x0078), top: B:220:0x0051 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x011c A[Catch: all -> 0x0055, TryCatch #0 {all -> 0x0055, blocks: (B:28:0x0051, B:31:0x0058, B:33:0x0064, B:42:0x007f, B:44:0x0090, B:45:0x009c, B:47:0x00a2, B:49:0x00b4, B:52:0x00bc, B:55:0x00c1, B:57:0x00cb, B:59:0x00cf, B:62:0x00de, B:65:0x00e8, B:67:0x00ec, B:70:0x00f4, B:73:0x00f9, B:75:0x0103, B:77:0x0107, B:80:0x0112, B:83:0x011c, B:85:0x0120, B:88:0x0128, B:91:0x012d, B:93:0x0137, B:95:0x013b, B:98:0x0146, B:101:0x0150, B:103:0x0154, B:106:0x015c, B:109:0x0161, B:111:0x016b, B:113:0x016f, B:116:0x017b, B:119:0x0186, B:121:0x018a, B:124:0x0192, B:127:0x0197, B:129:0x01a1, B:131:0x01a5, B:132:0x01ae, B:133:0x01b4, B:135:0x01b8, B:138:0x01c0, B:141:0x01c5, B:143:0x01cf, B:145:0x01d3, B:146:0x01dc, B:165:0x0225, B:168:0x0237, B:170:0x023d, B:172:0x0242, B:173:0x0245, B:175:0x024d, B:176:0x0250, B:189:0x027f, B:190:0x028b, B:192:0x0291, B:193:0x0296, B:199:0x02a8, B:201:0x02b3, B:207:0x02cb, B:178:0x0256, B:179:0x0259, B:181:0x0261, B:186:0x0275, B:187:0x0278, B:183:0x0269, B:185:0x026d, B:163:0x021e, B:39:0x0078), top: B:220:0x0051 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i, boolean z) throws Throwable {
        Map<String, Object> treeMap;
        boolean z2;
        Class<?> cls;
        String str;
        int i2;
        ObjectSerializer objectSerializer;
        MapSerializer mapSerializer = this;
        JSONSerializer jSONSerializer2 = jSONSerializer;
        Object obj3 = obj;
        SerializeWriter serializeWriter = jSONSerializer2.out;
        if (obj3 == null) {
            serializeWriter.writeNull();
            return;
        }
        Map<String, Object> innerMap = (Map) obj3;
        int i3 = SerializerFeature.MapSortField.mask;
        if ((serializeWriter.features & i3) != 0 || (i & i3) != 0) {
            if (innerMap instanceof JSONObject) {
                innerMap = ((JSONObject) innerMap).getInnerMap();
            }
            if ((innerMap instanceof SortedMap) || (innerMap instanceof LinkedHashMap)) {
                treeMap = innerMap;
            } else {
                try {
                    treeMap = new TreeMap(innerMap);
                } catch (Exception unused) {
                }
            }
        }
        if (jSONSerializer.containsReference(obj)) {
            jSONSerializer.writeReference(obj);
            return;
        }
        SerialContext serialContext = jSONSerializer2.context;
        jSONSerializer2.setContext(serialContext, obj3, obj2, 0);
        if (!z) {
            try {
                serializeWriter.write(123);
            } catch (Throwable th) {
                th = th;
            }
        }
        jSONSerializer2.incrementIndent();
        if (serializeWriter.isEnabled(SerializerFeature.WriteClassName)) {
            String str2 = jSONSerializer2.config.typeKey;
            Class<?> cls2 = treeMap.getClass();
            if ((cls2 == JSONObject.class || cls2 == HashMap.class || cls2 == LinkedHashMap.class) && treeMap.containsKey(str2)) {
                z2 = true;
                boolean z3 = z2;
                Class<?> cls3 = null;
                ObjectSerializer objectWriter = null;
                for (Map.Entry<String, Object> entry : treeMap.entrySet()) {
                    Object value = entry.getValue();
                    String key = entry.getKey();
                    List<PropertyPreFilter> list = jSONSerializer2.propertyPreFilters;
                    if (list == null || list.size() <= 0) {
                        List<PropertyPreFilter> list2 = mapSerializer.propertyPreFilters;
                        if (list2 == null || list2.size() <= 0) {
                            List<PropertyFilter> list3 = jSONSerializer2.propertyFilters;
                            if (list3 == null || list3.size() <= 0) {
                                List<PropertyFilter> list4 = mapSerializer.propertyFilters;
                                if (list4 != null && list4.size() > 0) {
                                    if (key == null || (key instanceof String)) {
                                        if (!mapSerializer.apply(jSONSerializer2, obj3, key, value)) {
                                            cls = cls3;
                                            mapSerializer = this;
                                            obj3 = obj;
                                            cls3 = cls;
                                        }
                                    } else if ((key.getClass().isPrimitive() || (key instanceof Number)) && !mapSerializer.apply(jSONSerializer2, obj3, JSON.toJSONString(key), value)) {
                                        cls = cls3;
                                        mapSerializer = this;
                                        obj3 = obj;
                                        cls3 = cls;
                                    }
                                }
                                List<NameFilter> list5 = jSONSerializer2.nameFilters;
                                if (list5 != null && list5.size() > 0) {
                                    if (key == null || (key instanceof String)) {
                                        key = mapSerializer.processKey(jSONSerializer2, obj3, key, value);
                                    } else if (key.getClass().isPrimitive() || (key instanceof Number)) {
                                        key = mapSerializer.processKey(jSONSerializer2, obj3, JSON.toJSONString(key), value);
                                    }
                                }
                                List<NameFilter> list6 = mapSerializer.nameFilters;
                                if (list6 != null && list6.size() > 0) {
                                    if (key == null || (key instanceof String)) {
                                        key = mapSerializer.processKey(jSONSerializer2, obj3, key, value);
                                    } else if (key.getClass().isPrimitive() || (key instanceof Number)) {
                                        key = mapSerializer.processKey(jSONSerializer2, obj3, JSON.toJSONString(key), value);
                                    }
                                }
                                if (key != null) {
                                    try {
                                        if (key instanceof String) {
                                            cls = cls3;
                                            str = key;
                                            jSONSerializer2 = jSONSerializer;
                                            i2 = i;
                                            value = processValue(jSONSerializer2, null, obj, str, value, i2);
                                        } else {
                                            if ((key instanceof Map) || (key instanceof Collection)) {
                                                cls = cls3;
                                                str = key;
                                            } else {
                                                String str3 = key;
                                                str = str3;
                                                cls = cls3;
                                                value = mapSerializer.processValue(jSONSerializer2, null, obj3, JSON.toJSONString(str3), value, i);
                                            }
                                            jSONSerializer2 = jSONSerializer;
                                            i2 = i;
                                        }
                                        Object obj4 = value;
                                        if (obj4 != null || SerializerFeature.isEnabled(serializeWriter.features, i2, SerializerFeature.WriteMapNullValue)) {
                                            if (str instanceof String) {
                                                String str4 = str;
                                                if (!z3) {
                                                    serializeWriter.write(44);
                                                }
                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                    jSONSerializer2.println();
                                                }
                                                serializeWriter.writeFieldName(str4, true);
                                            } else {
                                                if (!z3) {
                                                    serializeWriter.write(44);
                                                }
                                                if ((serializeWriter.isEnabled(NON_STRINGKEY_AS_STRING) || SerializerFeature.isEnabled(i2, SerializerFeature.WriteNonStringKeyAsString)) && !(str instanceof Enum)) {
                                                    jSONSerializer2.write(JSON.toJSONString(str));
                                                } else {
                                                    jSONSerializer2.write((Object) str);
                                                }
                                                serializeWriter.write(58);
                                            }
                                            if (obj4 == null) {
                                                serializeWriter.writeNull();
                                                mapSerializer = this;
                                                obj3 = obj;
                                                cls3 = cls;
                                                z3 = false;
                                            } else {
                                                Class<?> cls4 = obj4.getClass();
                                                if (cls4 != cls) {
                                                    objectWriter = jSONSerializer2.getObjectWriter(cls4);
                                                    cls = cls4;
                                                }
                                                ObjectSerializer objectSerializer2 = objectWriter;
                                                if (!SerializerFeature.isEnabled(i2, SerializerFeature.WriteClassName) || !(objectSerializer2 instanceof JavaBeanSerializer)) {
                                                    jSONSerializer2 = jSONSerializer;
                                                    objectSerializer = objectSerializer2;
                                                    objectSerializer.write(jSONSerializer2, obj4, str, null, i);
                                                } else if (type instanceof ParameterizedType) {
                                                    Type[] actualTypeArguments = ((ParameterizedType) type).getActualTypeArguments();
                                                    Type type2 = actualTypeArguments.length == 2 ? actualTypeArguments[1] : null;
                                                    ((JavaBeanSerializer) objectSerializer2).writeNoneASM(jSONSerializer2, obj4, str, type2, i2);
                                                    jSONSerializer2 = jSONSerializer;
                                                    objectSerializer = objectSerializer2;
                                                }
                                                obj3 = obj;
                                                objectWriter = objectSerializer;
                                                cls3 = cls;
                                                z3 = false;
                                                mapSerializer = this;
                                            }
                                        } else {
                                            mapSerializer = this;
                                            obj3 = obj;
                                            cls3 = cls;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        jSONSerializer2 = jSONSerializer;
                                    }
                                }
                            } else if (key == null || (key instanceof String)) {
                                if (!mapSerializer.apply(jSONSerializer2, obj3, key, value)) {
                                }
                                cls = cls3;
                                mapSerializer = this;
                                obj3 = obj;
                                cls3 = cls;
                            } else {
                                if ((key.getClass().isPrimitive() || (key instanceof Number)) && !mapSerializer.apply(jSONSerializer2, obj3, JSON.toJSONString(key), value)) {
                                }
                                cls = cls3;
                                mapSerializer = this;
                                obj3 = obj;
                                cls3 = cls;
                            }
                        } else if (key == null || (key instanceof String)) {
                            if (!mapSerializer.applyName(jSONSerializer2, obj3, key)) {
                            }
                            cls = cls3;
                            mapSerializer = this;
                            obj3 = obj;
                            cls3 = cls;
                        } else {
                            if ((key.getClass().isPrimitive() || (key instanceof Number)) && !mapSerializer.applyName(jSONSerializer2, obj3, JSON.toJSONString(key))) {
                            }
                            cls = cls3;
                            mapSerializer = this;
                            obj3 = obj;
                            cls3 = cls;
                        }
                    } else if (key == null || (key instanceof String)) {
                        if (!mapSerializer.applyName(jSONSerializer2, obj3, key)) {
                        }
                        cls = cls3;
                        mapSerializer = this;
                        obj3 = obj;
                        cls3 = cls;
                    } else {
                        if ((key.getClass().isPrimitive() || (key instanceof Number)) && !mapSerializer.applyName(jSONSerializer2, obj3, JSON.toJSONString(key))) {
                        }
                        cls = cls3;
                        mapSerializer = this;
                        obj3 = obj;
                        cls3 = cls;
                    }
                }
                jSONSerializer2.context = serialContext;
                jSONSerializer2.decrementIdent();
                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat) && treeMap.size() > 0) {
                    jSONSerializer2.println();
                }
                if (z) {
                    return;
                }
                serializeWriter.write(125);
                return;
            }
            serializeWriter.writeFieldName(str2);
            serializeWriter.writeString(obj3.getClass().getName());
            z2 = false;
            boolean z32 = z2;
            Class<?> cls32 = null;
            ObjectSerializer objectWriter2 = null;
            while (r13.hasNext()) {
            }
            jSONSerializer2.context = serialContext;
            jSONSerializer2.decrementIdent();
            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                jSONSerializer2.println();
            }
            if (z) {
            }
        } else {
            z2 = true;
            boolean z322 = z2;
            Class<?> cls322 = null;
            ObjectSerializer objectWriter22 = null;
            while (r13.hasNext()) {
            }
            jSONSerializer2.context = serialContext;
            jSONSerializer2.decrementIdent();
            if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
            }
            if (z) {
            }
        }
        jSONSerializer2.context = serialContext;
        throw th;
    }
}

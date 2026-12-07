package com.alibaba.fastjson.serializer;

import androidx.camera.video.AudioStats;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.util.FieldInfo;
import com.alibaba.fastjson.util.TypeUtils;
import com.heytap.sporthealth.blib.Consistents;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public class JavaBeanSerializer extends SerializeFilterable implements ObjectSerializer {
    protected final SerializeBeanInfo beanInfo;
    protected final FieldSerializer[] getters;
    private volatile transient long[] hashArray;
    private volatile transient short[] hashArrayMapping;
    protected final FieldSerializer[] sortedGetters;

    public JavaBeanSerializer(Class<?> cls) {
        this(cls, (Map<String, String>) null);
    }

    public static Map<String, String> createAliasMap(String... strArr) {
        HashMap map = new HashMap();
        for (String str : strArr) {
            map.put(str, str);
        }
        return map;
    }

    public boolean applyLabel(JSONSerializer jSONSerializer, String str) {
        List<LabelFilter> list = jSONSerializer.labelFilters;
        if (list != null) {
            Iterator<LabelFilter> it = list.iterator();
            while (it.hasNext()) {
                if (!it.next().apply(str)) {
                    return false;
                }
            }
        }
        List<LabelFilter> list2 = this.labelFilters;
        if (list2 == null) {
            return true;
        }
        Iterator<LabelFilter> it2 = list2.iterator();
        while (it2.hasNext()) {
            if (!it2.next().apply(str)) {
                return false;
            }
        }
        return true;
    }

    public BeanContext getBeanContext(int i) {
        return this.sortedGetters[i].fieldContext;
    }

    public Set<String> getFieldNames(Object obj) throws Exception {
        HashSet hashSet = new HashSet();
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            if (fieldSerializer.getPropertyValueDirect(obj) != null) {
                hashSet.add(fieldSerializer.fieldInfo.name);
            }
        }
        return hashSet;
    }

    public FieldSerializer getFieldSerializer(String str) {
        if (str == null) {
            return null;
        }
        int length = this.sortedGetters.length - 1;
        int i = 0;
        while (i <= length) {
            int i2 = (i + length) >>> 1;
            int iCompareTo = this.sortedGetters[i2].fieldInfo.name.compareTo(str);
            if (iCompareTo < 0) {
                i = i2 + 1;
            } else {
                if (iCompareTo <= 0) {
                    return this.sortedGetters[i2];
                }
                length = i2 - 1;
            }
        }
        return null;
    }

    public Type getFieldType(int i) {
        return this.sortedGetters[i].fieldInfo.fieldType;
    }

    public Object getFieldValue(Object obj, String str) {
        FieldSerializer fieldSerializer = getFieldSerializer(str);
        if (fieldSerializer == null) {
            throw new JSONException("field not found. " + str);
        }
        try {
            return fieldSerializer.getPropertyValue(obj);
        } catch (IllegalAccessException e) {
            throw new JSONException("getFieldValue error." + str, e);
        } catch (InvocationTargetException e2) {
            throw new JSONException("getFieldValue error." + str, e2);
        }
    }

    public List<Object> getFieldValues(Object obj) throws Exception {
        ArrayList arrayList = new ArrayList(this.sortedGetters.length);
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            arrayList.add(fieldSerializer.getPropertyValue(obj));
        }
        return arrayList;
    }

    public Map<String, Object> getFieldValuesMap(Object obj) throws Exception {
        LinkedHashMap linkedHashMap = new LinkedHashMap(this.sortedGetters.length);
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            boolean zIsEnabled = SerializerFeature.isEnabled(fieldSerializer.features, SerializerFeature.SkipTransientField);
            FieldInfo fieldInfo = fieldSerializer.fieldInfo;
            if (!zIsEnabled || fieldInfo == null || !fieldInfo.fieldTransient) {
                if (fieldInfo.unwrapped) {
                    Object json = JSON.toJSON(fieldSerializer.getPropertyValue(obj));
                    if (json instanceof Map) {
                        linkedHashMap.putAll((Map) json);
                    } else {
                        linkedHashMap.put(fieldSerializer.fieldInfo.name, fieldSerializer.getPropertyValue(obj));
                    }
                } else {
                    linkedHashMap.put(fieldInfo.name, fieldSerializer.getPropertyValue(obj));
                }
            }
        }
        return linkedHashMap;
    }

    public JSONType getJSONType() {
        return this.beanInfo.jsonType;
    }

    public List<Object> getObjectFieldValues(Object obj) throws Exception {
        ArrayList arrayList = new ArrayList(this.sortedGetters.length);
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            Class<?> cls = fieldSerializer.fieldInfo.fieldClass;
            if (!cls.isPrimitive() && !cls.getName().startsWith("java.lang.")) {
                arrayList.add(fieldSerializer.getPropertyValue(obj));
            }
        }
        return arrayList;
    }

    public int getSize(Object obj) throws Exception {
        int i = 0;
        for (FieldSerializer fieldSerializer : this.sortedGetters) {
            if (fieldSerializer.getPropertyValueDirect(obj) != null) {
                i++;
            }
        }
        return i;
    }

    public Class<?> getType() {
        return this.beanInfo.beanType;
    }

    public boolean isWriteAsArray(JSONSerializer jSONSerializer) {
        return isWriteAsArray(jSONSerializer, 0);
    }

    @Override // com.alibaba.fastjson.serializer.ObjectSerializer
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i, false);
    }

    public char writeAfter(JSONSerializer jSONSerializer, Object obj, char c) {
        List<AfterFilter> list = jSONSerializer.afterFilters;
        if (list != null) {
            Iterator<AfterFilter> it = list.iterator();
            while (it.hasNext()) {
                c = it.next().writeAfter(jSONSerializer, obj, c);
            }
        }
        List<AfterFilter> list2 = this.afterFilters;
        if (list2 != null) {
            Iterator<AfterFilter> it2 = list2.iterator();
            while (it2.hasNext()) {
                c = it2.next().writeAfter(jSONSerializer, obj, c);
            }
        }
        return c;
    }

    public void writeAsArray(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i);
    }

    public void writeAsArrayNonContext(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i);
    }

    public char writeBefore(JSONSerializer jSONSerializer, Object obj, char c) {
        List<BeforeFilter> list = jSONSerializer.beforeFilters;
        if (list != null) {
            Iterator<BeforeFilter> it = list.iterator();
            while (it.hasNext()) {
                c = it.next().writeBefore(jSONSerializer, obj, c);
            }
        }
        List<BeforeFilter> list2 = this.beforeFilters;
        if (list2 != null) {
            Iterator<BeforeFilter> it2 = list2.iterator();
            while (it2.hasNext()) {
                c = it2.next().writeBefore(jSONSerializer, obj, c);
            }
        }
        return c;
    }

    public void writeClassName(JSONSerializer jSONSerializer, String str, Object obj) {
        if (str == null) {
            str = jSONSerializer.config.typeKey;
        }
        jSONSerializer.out.writeFieldName(str, false);
        String name = this.beanInfo.typeName;
        if (name == null) {
            Class<?> superclass = obj.getClass();
            if (TypeUtils.isProxy(superclass)) {
                superclass = superclass.getSuperclass();
            }
            name = superclass.getName();
        }
        jSONSerializer.write(name);
    }

    public void writeDirectNonContext(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i);
    }

    public void writeNoneASM(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i) throws Throwable {
        write(jSONSerializer, obj, obj2, type, i, false);
    }

    public boolean writeReference(JSONSerializer jSONSerializer, Object obj, int i) {
        IdentityHashMap<Object, SerialContext> identityHashMap;
        SerialContext serialContext = jSONSerializer.context;
        int i2 = SerializerFeature.DisableCircularReferenceDetect.mask;
        if (serialContext == null || (serialContext.features & i2) != 0 || (i & i2) != 0 || (identityHashMap = jSONSerializer.references) == null || !identityHashMap.containsKey(obj)) {
            return false;
        }
        jSONSerializer.writeReference(obj);
        return true;
    }

    public JavaBeanSerializer(Class<?> cls, String... strArr) {
        this(cls, createAliasMap(strArr));
    }

    public boolean isWriteAsArray(JSONSerializer jSONSerializer, int i) {
        int i2 = SerializerFeature.BeanToArray.mask;
        return ((this.beanInfo.features & i2) == 0 && !jSONSerializer.out.beanToArray && (i & i2) == 0) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x037c A[Catch: all -> 0x02ac, Exception -> 0x02b1, TryCatch #7 {all -> 0x02ac, blocks: (B:221:0x02cc, B:223:0x02d0, B:225:0x02dc, B:229:0x02eb, B:231:0x02f3, B:233:0x02f7, B:236:0x0302, B:238:0x0306, B:240:0x030a, B:243:0x0314, B:245:0x0318, B:247:0x031c, B:250:0x0326, B:252:0x032a, B:254:0x032e, B:257:0x033c, B:259:0x0340, B:261:0x0344, B:264:0x0352, B:266:0x0356, B:268:0x035a, B:271:0x0368, B:273:0x036c, B:275:0x0370, B:279:0x037c, B:281:0x0380, B:283:0x0384, B:286:0x038f, B:288:0x039c, B:292:0x03a6, B:294:0x03ac, B:353:0x046b, B:355:0x046f, B:357:0x0473, B:360:0x047c, B:362:0x0484, B:363:0x048c, B:365:0x0492, B:299:0x03b8, B:300:0x03bb, B:302:0x03c1, B:304:0x03cd, B:311:0x03e3, B:316:0x03ed, B:317:0x03f6, B:319:0x03fb, B:322:0x0403, B:327:0x0410, B:329:0x0418, B:330:0x0421, B:332:0x042a, B:334:0x0431, B:335:0x0435, B:337:0x0438, B:338:0x043c, B:339:0x0440, B:341:0x0445, B:343:0x044a, B:344:0x044f, B:346:0x0453, B:348:0x0457, B:351:0x0463, B:352:0x0467, B:203:0x029c, B:205:0x02a4, B:369:0x049d, B:379:0x04c0, B:381:0x04c6, B:383:0x04ce, B:385:0x04d6), top: B:426:0x02cc }] */
    /* JADX WARN: Removed duplicated region for block: B:289:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x046f A[Catch: all -> 0x02ac, Exception -> 0x02b1, TryCatch #7 {all -> 0x02ac, blocks: (B:221:0x02cc, B:223:0x02d0, B:225:0x02dc, B:229:0x02eb, B:231:0x02f3, B:233:0x02f7, B:236:0x0302, B:238:0x0306, B:240:0x030a, B:243:0x0314, B:245:0x0318, B:247:0x031c, B:250:0x0326, B:252:0x032a, B:254:0x032e, B:257:0x033c, B:259:0x0340, B:261:0x0344, B:264:0x0352, B:266:0x0356, B:268:0x035a, B:271:0x0368, B:273:0x036c, B:275:0x0370, B:279:0x037c, B:281:0x0380, B:283:0x0384, B:286:0x038f, B:288:0x039c, B:292:0x03a6, B:294:0x03ac, B:353:0x046b, B:355:0x046f, B:357:0x0473, B:360:0x047c, B:362:0x0484, B:363:0x048c, B:365:0x0492, B:299:0x03b8, B:300:0x03bb, B:302:0x03c1, B:304:0x03cd, B:311:0x03e3, B:316:0x03ed, B:317:0x03f6, B:319:0x03fb, B:322:0x0403, B:327:0x0410, B:329:0x0418, B:330:0x0421, B:332:0x042a, B:334:0x0431, B:335:0x0435, B:337:0x0438, B:338:0x043c, B:339:0x0440, B:341:0x0445, B:343:0x044a, B:344:0x044f, B:346:0x0453, B:348:0x0457, B:351:0x0463, B:352:0x0467, B:203:0x029c, B:205:0x02a4, B:369:0x049d, B:379:0x04c0, B:381:0x04c6, B:383:0x04ce, B:385:0x04d6), top: B:426:0x02cc }] */
    /* JADX WARN: Removed duplicated region for block: B:367:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x04d6 A[Catch: all -> 0x02ac, Exception -> 0x02b1, TRY_LEAVE, TryCatch #7 {all -> 0x02ac, blocks: (B:221:0x02cc, B:223:0x02d0, B:225:0x02dc, B:229:0x02eb, B:231:0x02f3, B:233:0x02f7, B:236:0x0302, B:238:0x0306, B:240:0x030a, B:243:0x0314, B:245:0x0318, B:247:0x031c, B:250:0x0326, B:252:0x032a, B:254:0x032e, B:257:0x033c, B:259:0x0340, B:261:0x0344, B:264:0x0352, B:266:0x0356, B:268:0x035a, B:271:0x0368, B:273:0x036c, B:275:0x0370, B:279:0x037c, B:281:0x0380, B:283:0x0384, B:286:0x038f, B:288:0x039c, B:292:0x03a6, B:294:0x03ac, B:353:0x046b, B:355:0x046f, B:357:0x0473, B:360:0x047c, B:362:0x0484, B:363:0x048c, B:365:0x0492, B:299:0x03b8, B:300:0x03bb, B:302:0x03c1, B:304:0x03cd, B:311:0x03e3, B:316:0x03ed, B:317:0x03f6, B:319:0x03fb, B:322:0x0403, B:327:0x0410, B:329:0x0418, B:330:0x0421, B:332:0x042a, B:334:0x0431, B:335:0x0435, B:337:0x0438, B:338:0x043c, B:339:0x0440, B:341:0x0445, B:343:0x044a, B:344:0x044f, B:346:0x0453, B:348:0x0457, B:351:0x0463, B:352:0x0467, B:203:0x029c, B:205:0x02a4, B:369:0x049d, B:379:0x04c0, B:381:0x04c6, B:383:0x04ce, B:385:0x04d6), top: B:426:0x02cc }] */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0507 A[Catch: all -> 0x0055, TRY_ENTER, TryCatch #4 {all -> 0x0055, blocks: (B:26:0x0051, B:31:0x005c, B:33:0x005f, B:35:0x0067, B:36:0x006d, B:38:0x007a, B:40:0x007e, B:51:0x00a0, B:55:0x00ad, B:57:0x00be, B:66:0x00ea, B:76:0x00ff, B:84:0x0118, B:102:0x0149, B:105:0x0157, B:115:0x0187, B:118:0x0196, B:120:0x01a2, B:125:0x01b0, B:127:0x01be, B:129:0x01c2, B:133:0x01ce, B:135:0x01d2, B:136:0x01d5, B:138:0x01db, B:140:0x01df, B:143:0x01e7, B:145:0x01f5, B:147:0x01f9, B:151:0x0205, B:154:0x020b, B:162:0x021e, B:164:0x022c, B:166:0x0230, B:170:0x023c, B:172:0x0240, B:173:0x0246, B:175:0x024c, B:177:0x0250, B:181:0x025e, B:183:0x026c, B:185:0x0270, B:189:0x027c, B:191:0x0280, B:192:0x0284, B:194:0x028a, B:196:0x028e, B:390:0x04e5, B:393:0x0507, B:401:0x0557, B:403:0x055d, B:404:0x0575, B:406:0x0579, B:411:0x0583, B:412:0x0588, B:395:0x051e, B:397:0x0522, B:399:0x0526, B:400:0x0541, B:89:0x0123, B:42:0x0084, B:44:0x008a, B:46:0x008e, B:49:0x0096), top: B:423:0x0051 }] */
    /* JADX WARN: Removed duplicated region for block: B:394:0x051c  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x055d A[Catch: all -> 0x0055, TryCatch #4 {all -> 0x0055, blocks: (B:26:0x0051, B:31:0x005c, B:33:0x005f, B:35:0x0067, B:36:0x006d, B:38:0x007a, B:40:0x007e, B:51:0x00a0, B:55:0x00ad, B:57:0x00be, B:66:0x00ea, B:76:0x00ff, B:84:0x0118, B:102:0x0149, B:105:0x0157, B:115:0x0187, B:118:0x0196, B:120:0x01a2, B:125:0x01b0, B:127:0x01be, B:129:0x01c2, B:133:0x01ce, B:135:0x01d2, B:136:0x01d5, B:138:0x01db, B:140:0x01df, B:143:0x01e7, B:145:0x01f5, B:147:0x01f9, B:151:0x0205, B:154:0x020b, B:162:0x021e, B:164:0x022c, B:166:0x0230, B:170:0x023c, B:172:0x0240, B:173:0x0246, B:175:0x024c, B:177:0x0250, B:181:0x025e, B:183:0x026c, B:185:0x0270, B:189:0x027c, B:191:0x0280, B:192:0x0284, B:194:0x028a, B:196:0x028e, B:390:0x04e5, B:393:0x0507, B:401:0x0557, B:403:0x055d, B:404:0x0575, B:406:0x0579, B:411:0x0583, B:412:0x0588, B:395:0x051e, B:397:0x0522, B:399:0x0526, B:400:0x0541, B:89:0x0123, B:42:0x0084, B:44:0x008a, B:46:0x008e, B:49:0x0096), top: B:423:0x0051 }] */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0579 A[Catch: all -> 0x0055, TryCatch #4 {all -> 0x0055, blocks: (B:26:0x0051, B:31:0x005c, B:33:0x005f, B:35:0x0067, B:36:0x006d, B:38:0x007a, B:40:0x007e, B:51:0x00a0, B:55:0x00ad, B:57:0x00be, B:66:0x00ea, B:76:0x00ff, B:84:0x0118, B:102:0x0149, B:105:0x0157, B:115:0x0187, B:118:0x0196, B:120:0x01a2, B:125:0x01b0, B:127:0x01be, B:129:0x01c2, B:133:0x01ce, B:135:0x01d2, B:136:0x01d5, B:138:0x01db, B:140:0x01df, B:143:0x01e7, B:145:0x01f5, B:147:0x01f9, B:151:0x0205, B:154:0x020b, B:162:0x021e, B:164:0x022c, B:166:0x0230, B:170:0x023c, B:172:0x0240, B:173:0x0246, B:175:0x024c, B:177:0x0250, B:181:0x025e, B:183:0x026c, B:185:0x0270, B:189:0x027c, B:191:0x0280, B:192:0x0284, B:194:0x028a, B:196:0x028e, B:390:0x04e5, B:393:0x0507, B:401:0x0557, B:403:0x055d, B:404:0x0575, B:406:0x0579, B:411:0x0583, B:412:0x0588, B:395:0x051e, B:397:0x0522, B:399:0x0526, B:400:0x0541, B:89:0x0123, B:42:0x0084, B:44:0x008a, B:46:0x008e, B:49:0x0096), top: B:423:0x0051 }] */
    /* JADX WARN: Removed duplicated region for block: B:407:0x057e  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x02cc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x013a A[PHI: r20
  0x013a: PHI (r20v9 com.alibaba.fastjson.serializer.FieldSerializer) = 
  (r20v1 com.alibaba.fastjson.serializer.FieldSerializer)
  (r20v4 com.alibaba.fastjson.serializer.FieldSerializer)
  (r20v4 com.alibaba.fastjson.serializer.FieldSerializer)
  (r20v4 com.alibaba.fastjson.serializer.FieldSerializer)
  (r20v4 com.alibaba.fastjson.serializer.FieldSerializer)
  (r20v4 com.alibaba.fastjson.serializer.FieldSerializer)
  (r20v1 com.alibaba.fastjson.serializer.FieldSerializer)
  (r20v1 com.alibaba.fastjson.serializer.FieldSerializer)
  (r20v1 com.alibaba.fastjson.serializer.FieldSerializer)
 binds: [B:80:0x010b, B:96:0x0138, B:187:0x0278, B:168:0x0238, B:149:0x0201, B:131:0x01ca, B:85:0x011c, B:72:0x00f6, B:67:0x00ec] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void write(JSONSerializer jSONSerializer, Object obj, Object obj2, Type type, int i, boolean z) throws Throwable {
        FieldSerializer fieldSerializer;
        FieldInfo fieldInfo;
        Throwable cause;
        char c;
        int i2;
        FieldSerializer fieldSerializer2;
        SerialContext serialContext;
        boolean z2;
        Object propertyValueDirect;
        Object obj3;
        Object objTrim;
        Object objProcessValue;
        Object obj4;
        Object objDefaultValue;
        char c2;
        char c3;
        boolean z3;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        Type type2 = type;
        int i8 = i;
        SerializeWriter serializeWriter = jSONSerializer.out;
        if (obj == null) {
            serializeWriter.writeNull();
            return;
        }
        if (writeReference(jSONSerializer, obj, i8)) {
            return;
        }
        FieldSerializer[] fieldSerializerArr = serializeWriter.sortField ? this.sortedGetters : this.getters;
        SerialContext serialContext2 = jSONSerializer.context;
        if (!this.beanInfo.beanType.isEnum()) {
            jSONSerializer.setContext(serialContext2, obj, obj2, this.beanInfo.features, i8);
        }
        SerialContext serialContext3 = serialContext2;
        boolean zIsWriteAsArray = isWriteAsArray(jSONSerializer, i8);
        char c4 = zIsWriteAsArray ? AbstractJsonLexerKt.BEGIN_LIST : AbstractJsonLexerKt.BEGIN_OBJ;
        char c5 = zIsWriteAsArray ? AbstractJsonLexerKt.END_LIST : AbstractJsonLexerKt.END_OBJ;
        if (!z) {
            try {
                try {
                    serializeWriter.append(c4);
                } catch (Throwable th) {
                    th = th;
                    jSONSerializer.context = serialContext3;
                    throw th;
                }
            } catch (Exception e) {
                e = e;
                fieldSerializer = null;
                String str = "write javaBean error, fastjson version 1.2.83, class " + obj.getClass().getName();
                if (obj2 == null) {
                }
                if (e.getMessage() != null) {
                }
                if (!(e instanceof InvocationTargetException)) {
                }
                if (cause == null) {
                }
                throw new JSONException(str, e);
            }
        }
        if (fieldSerializerArr.length > 0 && serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
            jSONSerializer.incrementIndent();
            jSONSerializer.println();
        }
        int i9 = this.beanInfo.features;
        SerializerFeature serializerFeature = SerializerFeature.WriteClassName;
        int i10 = serializerFeature.mask;
        int i11 = i9 & i10;
        char c6 = AbstractJsonLexerKt.COMMA;
        try {
            if (i11 != 0 || (i8 & i10) != 0 || jSONSerializer.isWriteClassName(type2, obj)) {
                Class<?> cls = obj.getClass();
                if (cls != ((cls == type2 || !(type2 instanceof WildcardType)) ? type2 : TypeUtils.getClass(type2))) {
                    writeClassName(jSONSerializer, this.beanInfo.typeKey, obj);
                    c = ',';
                }
                boolean zIsEnabled = serializeWriter.isEnabled(serializerFeature);
                boolean z4 = writeBefore(jSONSerializer, obj, c) != ',';
                boolean zIsEnabled2 = serializeWriter.isEnabled(SerializerFeature.SkipTransientField);
                boolean zIsEnabled3 = serializeWriter.isEnabled(SerializerFeature.IgnoreNonFieldGetter);
                boolean z5 = z4;
                i2 = 0;
                fieldSerializer2 = null;
                while (i2 < fieldSerializerArr.length) {
                    try {
                        try {
                            try {
                                fieldSerializer = fieldSerializerArr[i2];
                                boolean z6 = zIsWriteAsArray;
                                FieldInfo fieldInfo2 = fieldSerializer.fieldInfo;
                                Field field = fieldInfo2.field;
                                int i12 = i2;
                                String str2 = fieldInfo2.name;
                                Class<?> cls2 = fieldInfo2.fieldClass;
                                boolean zIsEnabled4 = SerializerFeature.isEnabled(serializeWriter.features, fieldInfo2.serialzeFeatures, SerializerFeature.UseSingleQuotes);
                                boolean z7 = serializeWriter.quoteFieldNames && !zIsEnabled4;
                                if ((!zIsEnabled2 || !fieldInfo2.fieldTransient) && (!zIsEnabled3 || field != null)) {
                                    if (applyName(jSONSerializer, obj, str2) && applyLabel(jSONSerializer, fieldInfo2.label)) {
                                        z2 = false;
                                    } else {
                                        if (z6) {
                                            z2 = true;
                                        }
                                        serialContext = serialContext3;
                                        c2 = c5;
                                        c3 = AbstractJsonLexerKt.COMMA;
                                    }
                                    if (!str2.equals(this.beanInfo.typeKey) || !jSONSerializer.isWriteClassName(type2, obj)) {
                                        if (z2) {
                                            propertyValueDirect = null;
                                            if (apply(jSONSerializer, obj, str2, propertyValueDirect)) {
                                                if (cls2 == String.class) {
                                                    obj3 = propertyValueDirect;
                                                    if ("trim".equals(fieldInfo2.format) && obj3 != null) {
                                                        objTrim = ((String) obj3).trim();
                                                    }
                                                    String strProcessKey = processKey(jSONSerializer, obj, str2, objTrim);
                                                    objProcessValue = processValue(jSONSerializer, fieldSerializer.fieldContext, obj, str2, objTrim, i8);
                                                    if (objProcessValue != null) {
                                                        obj4 = objProcessValue;
                                                        int i13 = fieldInfo2.serialzeFeatures;
                                                        JSONField annotation = fieldInfo2.getAnnotation();
                                                        JSONType jSONType = this.beanInfo.jsonType;
                                                        int iOf = jSONType != null ? i13 | SerializerFeature.of(jSONType.serialzeFeatures()) : i13;
                                                        if (annotation != null) {
                                                            i3 = iOf;
                                                            if (!"".equals(annotation.defaultValue())) {
                                                                objDefaultValue = annotation.defaultValue();
                                                            }
                                                            serialContext = serialContext3;
                                                            if (objDefaultValue == null) {
                                                                try {
                                                                    try {
                                                                        if (!serializeWriter.notWriteDefaultValue) {
                                                                            int i14 = fieldInfo2.serialzeFeatures;
                                                                            int i15 = SerializerFeature.NotWriteDefaultValue.mask;
                                                                            if ((i14 & i15) == 0 && (this.beanInfo.features & i15) == 0) {
                                                                                c2 = c5;
                                                                            }
                                                                            if (z5) {
                                                                                c3 = AbstractJsonLexerKt.COMMA;
                                                                            } else if (fieldInfo2.unwrapped && (objDefaultValue instanceof Map) && ((Map) objDefaultValue).size() == 0) {
                                                                                c3 = AbstractJsonLexerKt.COMMA;
                                                                            } else {
                                                                                c3 = AbstractJsonLexerKt.COMMA;
                                                                                serializeWriter.write(44);
                                                                                if (serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                                                                                    jSONSerializer.println();
                                                                                }
                                                                            }
                                                                            if (strProcessKey == str2) {
                                                                                if (z6) {
                                                                                    z3 = true;
                                                                                } else {
                                                                                    z3 = true;
                                                                                    serializeWriter.writeFieldName(strProcessKey, true);
                                                                                }
                                                                                jSONSerializer.write(objDefaultValue);
                                                                            } else {
                                                                                z3 = true;
                                                                                if (objTrim != objDefaultValue) {
                                                                                    if (!z6) {
                                                                                        fieldSerializer.writePrefix(jSONSerializer);
                                                                                    }
                                                                                    jSONSerializer.write(objDefaultValue);
                                                                                } else {
                                                                                    if (!z6) {
                                                                                        boolean zIsAssignableFrom = Map.class.isAssignableFrom(cls2);
                                                                                        boolean z8 = !(cls2.isPrimitive() || cls2.getName().startsWith("java.")) || cls2 == Object.class;
                                                                                        if (zIsEnabled || !fieldInfo2.unwrapped || (!zIsAssignableFrom && !z8)) {
                                                                                            if (z7) {
                                                                                                char[] cArr = fieldInfo2.name_chars;
                                                                                                serializeWriter.write(cArr, 0, cArr.length);
                                                                                            } else {
                                                                                                fieldSerializer.writePrefix(jSONSerializer);
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    if (z6) {
                                                                                        fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                                    } else {
                                                                                        JSONField annotation2 = fieldInfo2.getAnnotation();
                                                                                        if (cls2 == String.class && (annotation2 == null || annotation2.serializeUsing() == Void.class)) {
                                                                                            if (objDefaultValue == null) {
                                                                                                int iOf2 = fieldSerializer.features;
                                                                                                JSONType jSONType2 = this.beanInfo.jsonType;
                                                                                                if (jSONType2 != null) {
                                                                                                    iOf2 |= SerializerFeature.of(jSONType2.serialzeFeatures());
                                                                                                }
                                                                                                int i16 = serializeWriter.features;
                                                                                                int i17 = SerializerFeature.WriteNullStringAsEmpty.mask;
                                                                                                if (((i16 & i17) == 0 || (SerializerFeature.WriteMapNullValue.mask & iOf2) != 0) && (iOf2 & i17) == 0) {
                                                                                                    serializeWriter.writeNull();
                                                                                                } else {
                                                                                                    serializeWriter.writeString("");
                                                                                                }
                                                                                            } else {
                                                                                                String str3 = (String) objDefaultValue;
                                                                                                if (zIsEnabled4) {
                                                                                                    serializeWriter.writeStringWithSingleQuote(str3);
                                                                                                } else {
                                                                                                    serializeWriter.writeStringWithDoubleQuote(str3, (char) 0);
                                                                                                }
                                                                                            }
                                                                                        } else if (fieldInfo2.unwrapped && (objDefaultValue instanceof Map) && ((Map) objDefaultValue).size() == 0) {
                                                                                            z5 = false;
                                                                                        } else {
                                                                                            fieldSerializer.writeValue(jSONSerializer, objDefaultValue);
                                                                                        }
                                                                                    }
                                                                                    if (!fieldInfo2.unwrapped || !(objDefaultValue instanceof Map)) {
                                                                                        z5 = z3;
                                                                                        break;
                                                                                    }
                                                                                    Map map = (Map) objDefaultValue;
                                                                                    if (map.size() != 0) {
                                                                                        if (!jSONSerializer.isEnabled(SerializerFeature.WriteMapNullValue)) {
                                                                                            Iterator it = map.values().iterator();
                                                                                            while (it.hasNext()) {
                                                                                                if (it.next() != null) {
                                                                                                    z5 = z3;
                                                                                                    break;
                                                                                                    break;
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                            if (!fieldInfo2.unwrapped) {
                                                                                z5 = z3;
                                                                                break;
                                                                                break;
                                                                            }
                                                                        }
                                                                        Class<?> cls3 = fieldInfo2.fieldClass;
                                                                        c2 = c5;
                                                                        if ((cls3 != Byte.TYPE || !(objDefaultValue instanceof Byte) || ((Byte) objDefaultValue).byteValue() != 0) && ((cls3 != Short.TYPE || !(objDefaultValue instanceof Short) || ((Short) objDefaultValue).shortValue() != 0) && ((cls3 != Integer.TYPE || !(objDefaultValue instanceof Integer) || ((Integer) objDefaultValue).intValue() != 0) && ((cls3 != Long.TYPE || !(objDefaultValue instanceof Long) || ((Long) objDefaultValue).longValue() != 0) && ((cls3 != Float.TYPE || !(objDefaultValue instanceof Float) || ((Float) objDefaultValue).floatValue() != 0.0f) && ((cls3 != Double.TYPE || !(objDefaultValue instanceof Double) || ((Double) objDefaultValue).doubleValue() != AudioStats.AUDIO_AMPLITUDE_NONE) && (cls3 != Boolean.TYPE || !(objDefaultValue instanceof Boolean) || ((Boolean) objDefaultValue).booleanValue()))))))) {
                                                                            if (z5) {
                                                                            }
                                                                            if (strProcessKey == str2) {
                                                                            }
                                                                            if (!fieldInfo2.unwrapped) {
                                                                            }
                                                                        }
                                                                        c3 = AbstractJsonLexerKt.COMMA;
                                                                    } catch (Throwable th2) {
                                                                        th = th2;
                                                                        serialContext3 = serialContext;
                                                                        jSONSerializer.context = serialContext3;
                                                                        throw th;
                                                                    }
                                                                } catch (Exception e2) {
                                                                    e = e2;
                                                                    fieldSerializer = fieldSerializer2;
                                                                    serialContext3 = serialContext;
                                                                    String str4 = "write javaBean error, fastjson version 1.2.83, class " + obj.getClass().getName();
                                                                    if (obj2 == null) {
                                                                    }
                                                                    if (e.getMessage() != null) {
                                                                    }
                                                                    if (!(e instanceof InvocationTargetException)) {
                                                                    }
                                                                    if (cause == null) {
                                                                    }
                                                                    throw new JSONException(str4, e);
                                                                }
                                                            }
                                                        } else {
                                                            i3 = iOf;
                                                        }
                                                        if (cls2 == Boolean.class) {
                                                            int i18 = SerializerFeature.WriteNullBooleanAsFalse.mask;
                                                            int i19 = SerializerFeature.WriteMapNullValue.mask;
                                                            int i20 = i18 | i19;
                                                            if (z6 || (i3 & i20) != 0) {
                                                                i7 = i19;
                                                            } else {
                                                                i7 = i19;
                                                                if ((serializeWriter.features & i20) == 0) {
                                                                    serialContext = serialContext3;
                                                                    c2 = c5;
                                                                    c3 = AbstractJsonLexerKt.COMMA;
                                                                }
                                                            }
                                                            objDefaultValue = (i3 & i18) != 0 ? Boolean.FALSE : ((serializeWriter.features & i18) == 0 || (i3 & i7) != 0) ? obj4 : Boolean.FALSE;
                                                            serialContext = serialContext3;
                                                            if (objDefaultValue == null) {
                                                            }
                                                        } else if (cls2 == String.class) {
                                                            int i21 = SerializerFeature.WriteNullStringAsEmpty.mask;
                                                            int i22 = SerializerFeature.WriteMapNullValue.mask;
                                                            int i23 = i21 | i22;
                                                            if (z6 || (i3 & i23) != 0) {
                                                                i6 = i22;
                                                            } else {
                                                                i6 = i22;
                                                                if ((serializeWriter.features & i23) == 0) {
                                                                    serialContext = serialContext3;
                                                                    c2 = c5;
                                                                    c3 = AbstractJsonLexerKt.COMMA;
                                                                }
                                                            }
                                                            if ((i3 & i21) != 0 || ((serializeWriter.features & i21) != 0 && (i3 & i6) == 0)) {
                                                                objDefaultValue = "";
                                                            }
                                                            serialContext = serialContext3;
                                                            if (objDefaultValue == null) {
                                                            }
                                                        } else if (Number.class.isAssignableFrom(cls2)) {
                                                            int i24 = SerializerFeature.WriteNullNumberAsZero.mask;
                                                            int i25 = SerializerFeature.WriteMapNullValue.mask;
                                                            int i26 = i24 | i25;
                                                            if (z6 || (i3 & i26) != 0) {
                                                                i5 = i25;
                                                            } else {
                                                                i5 = i25;
                                                                if ((serializeWriter.features & i26) == 0) {
                                                                    serialContext = serialContext3;
                                                                    c2 = c5;
                                                                    c3 = AbstractJsonLexerKt.COMMA;
                                                                }
                                                            }
                                                            if ((i3 & i24) != 0) {
                                                                objDefaultValue = 0;
                                                            } else if ((serializeWriter.features & i24) != 0 && (i3 & i5) == 0) {
                                                                objDefaultValue = 0;
                                                            }
                                                            serialContext = serialContext3;
                                                            if (objDefaultValue == null) {
                                                            }
                                                        } else if (Collection.class.isAssignableFrom(cls2)) {
                                                            int i27 = SerializerFeature.WriteNullListAsEmpty.mask;
                                                            int i28 = SerializerFeature.WriteMapNullValue.mask;
                                                            int i29 = i27 | i28;
                                                            if (z6 || (i3 & i29) != 0) {
                                                                i4 = i28;
                                                            } else {
                                                                i4 = i28;
                                                                if ((serializeWriter.features & i29) == 0) {
                                                                    serialContext = serialContext3;
                                                                    c2 = c5;
                                                                    c3 = AbstractJsonLexerKt.COMMA;
                                                                }
                                                            }
                                                            if ((i3 & i27) != 0) {
                                                                objDefaultValue = Collections.EMPTY_LIST;
                                                            } else if ((serializeWriter.features & i27) != 0 && (i3 & i4) == 0) {
                                                                objDefaultValue = Collections.EMPTY_LIST;
                                                            }
                                                            serialContext = serialContext3;
                                                            if (objDefaultValue == null) {
                                                            }
                                                        } else {
                                                            if (!z6 && !fieldSerializer.writeNull) {
                                                                SerializerFeature serializerFeature2 = SerializerFeature.WriteMapNullValue;
                                                                serialContext = serialContext3;
                                                                if (!serializeWriter.isEnabled(serializerFeature2.mask) && (i3 & serializerFeature2.mask) == 0) {
                                                                    c2 = c5;
                                                                    c3 = AbstractJsonLexerKt.COMMA;
                                                                }
                                                            }
                                                            objDefaultValue = obj4;
                                                            if (objDefaultValue == null) {
                                                            }
                                                        }
                                                    } else {
                                                        obj4 = objProcessValue;
                                                    }
                                                    serialContext = serialContext3;
                                                    objDefaultValue = obj4;
                                                    if (objDefaultValue == null) {
                                                    }
                                                } else {
                                                    obj3 = propertyValueDirect;
                                                }
                                                objTrim = obj3;
                                                String strProcessKey2 = processKey(jSONSerializer, obj, str2, objTrim);
                                                objProcessValue = processValue(jSONSerializer, fieldSerializer.fieldContext, obj, str2, objTrim, i8);
                                                if (objProcessValue != null) {
                                                }
                                                serialContext = serialContext3;
                                                objDefaultValue = obj4;
                                                if (objDefaultValue == null) {
                                                }
                                            } else {
                                                serialContext = serialContext3;
                                                c2 = c5;
                                                c3 = AbstractJsonLexerKt.COMMA;
                                            }
                                        } else {
                                            try {
                                                propertyValueDirect = fieldSerializer.getPropertyValueDirect(obj);
                                            } catch (InvocationTargetException e3) {
                                                try {
                                                    if (!serializeWriter.isEnabled(SerializerFeature.IgnoreErrorGetter)) {
                                                        serialContext = serialContext3;
                                                        try {
                                                            throw e3;
                                                        } catch (Exception e4) {
                                                            e = e4;
                                                            serialContext3 = serialContext;
                                                            String str42 = "write javaBean error, fastjson version 1.2.83, class " + obj.getClass().getName();
                                                            if (obj2 == null) {
                                                            }
                                                            if (e.getMessage() != null) {
                                                            }
                                                            if (!(e instanceof InvocationTargetException)) {
                                                            }
                                                            if (cause == null) {
                                                            }
                                                            throw new JSONException(str42, e);
                                                        }
                                                    }
                                                    fieldSerializer2 = fieldSerializer;
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    String str422 = "write javaBean error, fastjson version 1.2.83, class " + obj.getClass().getName();
                                                    if (obj2 == null) {
                                                    }
                                                    if (e.getMessage() != null) {
                                                    }
                                                    if (!(e instanceof InvocationTargetException)) {
                                                    }
                                                    if (cause == null) {
                                                    }
                                                    throw new JSONException(str422, e);
                                                }
                                            }
                                            if (apply(jSONSerializer, obj, str2, propertyValueDirect)) {
                                            }
                                        }
                                    }
                                }
                                type2 = type;
                                i8 = i;
                                i2 = i12 + 1;
                                c6 = c3;
                                zIsWriteAsArray = z6;
                                c5 = c2;
                                serialContext3 = serialContext;
                            } catch (Exception e6) {
                                e = e6;
                                fieldSerializer = fieldSerializer2;
                                String str4222 = "write javaBean error, fastjson version 1.2.83, class " + obj.getClass().getName();
                                if (obj2 == null) {
                                }
                                if (e.getMessage() != null) {
                                }
                                if (!(e instanceof InvocationTargetException)) {
                                }
                                if (cause == null) {
                                }
                                throw new JSONException(str4222, e);
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Exception e7) {
                        e = e7;
                    }
                }
                serialContext = serialContext3;
                char c7 = c5;
                writeAfter(jSONSerializer, obj, !z5 ? c6 : (char) 0);
                if (fieldSerializerArr.length > 0 && serializeWriter.isEnabled(SerializerFeature.PrettyFormat)) {
                    jSONSerializer.decrementIdent();
                    jSONSerializer.println();
                }
                if (!z) {
                    serializeWriter.append(c7);
                }
                jSONSerializer.context = serialContext;
                return;
            }
            writeAfter(jSONSerializer, obj, !z5 ? c6 : (char) 0);
            if (fieldSerializerArr.length > 0) {
                jSONSerializer.decrementIdent();
                jSONSerializer.println();
            }
            if (!z) {
            }
            jSONSerializer.context = serialContext;
            return;
        } catch (Exception e8) {
            e = e8;
            serialContext3 = serialContext;
            fieldSerializer = fieldSerializer2;
            String str42222 = "write javaBean error, fastjson version 1.2.83, class " + obj.getClass().getName();
            if (obj2 == null) {
                str42222 = str42222 + ", fieldName : " + obj2;
            } else if (fieldSerializer != null && (fieldInfo = fieldSerializer.fieldInfo) != null) {
                if (fieldInfo.method != null) {
                    str42222 = str42222 + ", method : " + fieldInfo.method.getName();
                } else {
                    str42222 = str42222 + ", fieldName : " + fieldSerializer.fieldInfo.name;
                }
            }
            if (e.getMessage() != null) {
                str42222 = str42222 + Consistents.SPLIT_DOS + e.getMessage();
            }
            cause = !(e instanceof InvocationTargetException) ? e.getCause() : null;
            if (cause == null) {
                e = cause;
            }
            throw new JSONException(str42222, e);
        }
        c = 0;
        boolean zIsEnabled5 = serializeWriter.isEnabled(serializerFeature);
        if (writeBefore(jSONSerializer, obj, c) != ',') {
        }
        boolean zIsEnabled22 = serializeWriter.isEnabled(SerializerFeature.SkipTransientField);
        boolean zIsEnabled32 = serializeWriter.isEnabled(SerializerFeature.IgnoreNonFieldGetter);
        boolean z52 = z4;
        i2 = 0;
        fieldSerializer2 = null;
        while (i2 < fieldSerializerArr.length) {
        }
        serialContext = serialContext3;
        char c72 = c5;
    }

    public JavaBeanSerializer(Class<?> cls, Map<String, String> map) {
        this(TypeUtils.buildBeanInfo(cls, map, null));
    }

    public JavaBeanSerializer(SerializeBeanInfo serializeBeanInfo) {
        FieldSerializer[] fieldSerializerArr;
        this.beanInfo = serializeBeanInfo;
        this.sortedGetters = new FieldSerializer[serializeBeanInfo.sortedFields.length];
        int i = 0;
        while (true) {
            fieldSerializerArr = this.sortedGetters;
            if (i >= fieldSerializerArr.length) {
                break;
            }
            fieldSerializerArr[i] = new FieldSerializer(serializeBeanInfo.beanType, serializeBeanInfo.sortedFields[i]);
            i++;
        }
        FieldInfo[] fieldInfoArr = serializeBeanInfo.fields;
        if (fieldInfoArr == serializeBeanInfo.sortedFields) {
            this.getters = fieldSerializerArr;
        } else {
            this.getters = new FieldSerializer[fieldInfoArr.length];
            int i2 = 0;
            while (true) {
                if (i2 >= this.getters.length) {
                    break;
                }
                FieldSerializer fieldSerializer = getFieldSerializer(serializeBeanInfo.fields[i2].name);
                if (fieldSerializer == null) {
                    FieldSerializer[] fieldSerializerArr2 = this.sortedGetters;
                    System.arraycopy(fieldSerializerArr2, 0, this.getters, 0, fieldSerializerArr2.length);
                    break;
                } else {
                    this.getters[i2] = fieldSerializer;
                    i2++;
                }
            }
        }
        JSONType jSONType = serializeBeanInfo.jsonType;
        if (jSONType != null) {
            for (Class<? extends SerializeFilter> cls : jSONType.serialzeFilters()) {
                try {
                    addFilter(cls.getConstructor(null).newInstance(null));
                } catch (Exception unused) {
                }
            }
        }
    }

    public FieldSerializer getFieldSerializer(long j) {
        PropertyNamingStrategy[] propertyNamingStrategyArrValues;
        int iBinarySearch;
        if (this.hashArray == null) {
            propertyNamingStrategyArrValues = PropertyNamingStrategy.values();
            long[] jArr = new long[this.sortedGetters.length * propertyNamingStrategyArrValues.length];
            int i = 0;
            int i2 = 0;
            while (true) {
                FieldSerializer[] fieldSerializerArr = this.sortedGetters;
                if (i >= fieldSerializerArr.length) {
                    break;
                }
                String str = fieldSerializerArr[i].fieldInfo.name;
                jArr[i2] = TypeUtils.fnv1a_64(str);
                i2++;
                for (PropertyNamingStrategy propertyNamingStrategy : propertyNamingStrategyArrValues) {
                    String strTranslate = propertyNamingStrategy.translate(str);
                    if (!str.equals(strTranslate)) {
                        jArr[i2] = TypeUtils.fnv1a_64(strTranslate);
                        i2++;
                    }
                }
                i++;
            }
            Arrays.sort(jArr, 0, i2);
            this.hashArray = new long[i2];
            System.arraycopy(jArr, 0, this.hashArray, 0, i2);
        } else {
            propertyNamingStrategyArrValues = null;
        }
        int iBinarySearch2 = Arrays.binarySearch(this.hashArray, j);
        if (iBinarySearch2 < 0) {
            return null;
        }
        if (this.hashArrayMapping == null) {
            if (propertyNamingStrategyArrValues == null) {
                propertyNamingStrategyArrValues = PropertyNamingStrategy.values();
            }
            short[] sArr = new short[this.hashArray.length];
            Arrays.fill(sArr, (short) -1);
            int i3 = 0;
            while (true) {
                FieldSerializer[] fieldSerializerArr2 = this.sortedGetters;
                if (i3 >= fieldSerializerArr2.length) {
                    break;
                }
                String str2 = fieldSerializerArr2[i3].fieldInfo.name;
                int iBinarySearch3 = Arrays.binarySearch(this.hashArray, TypeUtils.fnv1a_64(str2));
                if (iBinarySearch3 >= 0) {
                    sArr[iBinarySearch3] = (short) i3;
                }
                for (PropertyNamingStrategy propertyNamingStrategy2 : propertyNamingStrategyArrValues) {
                    String strTranslate2 = propertyNamingStrategy2.translate(str2);
                    if (!str2.equals(strTranslate2) && (iBinarySearch = Arrays.binarySearch(this.hashArray, TypeUtils.fnv1a_64(strTranslate2))) >= 0) {
                        sArr[iBinarySearch] = (short) i3;
                    }
                }
                i3++;
            }
            this.hashArrayMapping = sArr;
        }
        short s = this.hashArrayMapping[iBinarySearch2];
        if (s != -1) {
            return this.sortedGetters[s];
        }
        return null;
    }

    public Object getFieldValue(Object obj, String str, long j, boolean z) {
        FieldSerializer fieldSerializer = getFieldSerializer(j);
        if (fieldSerializer == null) {
            if (!z) {
                return null;
            }
            throw new JSONException("field not found. " + str);
        }
        try {
            return fieldSerializer.getPropertyValue(obj);
        } catch (IllegalAccessException e) {
            throw new JSONException("getFieldValue error." + str, e);
        } catch (InvocationTargetException e2) {
            throw new JSONException("getFieldValue error." + str, e2);
        }
    }
}

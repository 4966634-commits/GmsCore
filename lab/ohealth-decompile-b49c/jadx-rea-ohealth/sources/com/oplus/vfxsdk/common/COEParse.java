package com.oplus.vfxsdk.common;

import android.os.Trace;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.media3.datasource.cache.CacheDataSink;
import com.heytap.accessory.constant.Constants;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.vision.t5l;
import com.oplus.aiunit.vision.un7;
import java.io.ByteArrayInputStream;
import java.nio.ByteBuffer;
import java.nio.channels.Channels;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Keep
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ0\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00042\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00130\u0012j\b\u0012\u0004\u0012\u00020\u0013`\u0014H\u0002J2\u0010\u0015\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0017\u0018\u0001`\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002JF\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\f2\"\u0010\u001e\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0016j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001`\u00182\b\b\u0002\u0010\u001f\u001a\u00020 H\u0002JQ\u0010!\u001a.\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"\u0018\u00010\u0016j\u0016\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\"\u0018\u0001`\u00182\b\u0010$\u001a\u0004\u0018\u00010\u000f2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\"H\u0002¢\u0006\u0002\u0010'JF\u0010(\u001a\u00020&2\u0006\u0010)\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\f2\"\u0010\u001e\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0016j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001`\u00182\b\b\u0002\u0010*\u001a\u00020 H\u0002JG\u0010+\u001a\b\u0012\u0004\u0012\u00020&0\"2\u0006\u0010,\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\f2\"\u0010\u001e\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00010\u0016j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0001`\u0018H\u0002¢\u0006\u0002\u0010-J%\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00010\"2\b\u0010/\u001a\u0004\u0018\u00010\u00042\u0006\u00100\u001a\u00020\u000fH\u0002¢\u0006\u0002\u00101R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u00062"}, d2 = {"Lcom/oplus/vfxsdk/common/COEParse;", "", "()V", "TAG", "", "getTAG", "()Ljava/lang/String;", "parse", "Lcom/oplus/vfxsdk/common/COEData;", "contentBytes", "", "isZip", "", "parseAnimKey", "animKeys", "Lorg/json/JSONObject;", "key", "animValues", "Ljava/util/ArrayList;", "Lcom/oplus/vfxsdk/common/AnimKey;", "Lkotlin/collections/ArrayList;", "parseAnimator", "Ljava/util/HashMap;", "Lcom/oplus/vfxsdk/common/AnimatorValue;", "Lkotlin/collections/HashMap;", "animators", "Lorg/json/JSONArray;", "parseLayer", "Lcom/oplus/vfxsdk/common/Layer;", "layerJSONObject", "urlMap", "defaultLayerOrder", "", "parseParams", "", "Lcom/oplus/vfxsdk/common/PassParams;", Constants.EXTRA_PARAMS, "rendPassArray", "Lcom/oplus/vfxsdk/common/RendPass;", "(Lorg/json/JSONObject;[Lcom/oplus/vfxsdk/common/RendPass;)Ljava/util/HashMap;", "parseRender", "renderJSONObject", "defaultOrder", "parseRenders", "rendersJSONArray", "(Lorg/json/JSONArray;ZLjava/util/HashMap;)[Lcom/oplus/vfxsdk/common/RendPass;", "parseUniformValue", "type", "paramJSON", "(Ljava/lang/String;Lorg/json/JSONObject;)[Ljava/lang/Object;", "coecommon.1.1.0_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCOEParse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 COEParse.kt\ncom/oplus/vfxsdk/common/COEParse\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n*L\n1#1,501:1\n1#2:502\n1549#3:503\n1620#3,3:504\n1549#3:511\n1620#3,3:512\n37#4,2:507\n37#4,2:515\n37#4,2:518\n37#4,2:520\n37#4,2:523\n37#4,2:525\n37#4,2:527\n37#4,2:529\n37#4,2:531\n37#4,2:533\n32#5:509\n32#5:510\n33#5:517\n33#5:522\n*S KotlinDebug\n*F\n+ 1 COEParse.kt\ncom/oplus/vfxsdk/common/COEParse\n*L\n224#1:503\n224#1:504,3\n411#1:511\n411#1:512,3\n225#1:507,2\n411#1:515,2\n435#1:518,2\n437#1:520,2\n471#1:523,2\n478#1:525,2\n481#1:527,2\n485#1:529,2\n490#1:531,2\n495#1:533,2\n397#1:509\n403#1:510\n403#1:517\n397#1:522\n*E\n"})
/* loaded from: classes12.dex */
public final class COEParse {

    @NotNull
    private final String TAG = "COEParse";

    private final boolean parseAnimKey(JSONObject animKeys, String key, ArrayList<AnimKey> animValues) throws JSONException {
        Float[] fArr;
        if (animKeys.optJSONArray(key) == null) {
            return false;
        }
        int length = animKeys.getJSONArray(key).length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = animKeys.getJSONArray(key).getJSONObject(i);
            float fOptDouble = (float) jSONObject.optDouble("time");
            float fOptDouble2 = (float) jSONObject.optDouble("value");
            String strOptString = jSONObject.optString("type");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("bezier");
            if (jSONArrayOptJSONArray != null) {
                IntRange intRangeUntil = RangesKt.until(0, jSONArrayOptJSONArray.length());
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
                Iterator<Integer> it = intRangeUntil.iterator();
                while (it.hasNext()) {
                    arrayList.add(Float.valueOf((float) jSONArrayOptJSONArray.getDouble(((IntIterator) it).nextInt())));
                }
                fArr = (Float[]) arrayList.toArray(new Float[0]);
            } else {
                fArr = new Float[]{Float.valueOf(0.3f), Float.valueOf(0.0f), Float.valueOf(0.1f), Float.valueOf(1.0f)};
            }
            Intrinsics.checkNotNull(strOptString);
            animValues.add(new AnimKey(fOptDouble, fOptDouble2, strOptString, fArr));
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d5, code lost:
    
        if (r3.equals(androidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_FLOAT) == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d8, code lost:
    
        r27 = r7;
        r28 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00e4, code lost:
    
        if (r3.equals("Range") == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00eb, code lost:
    
        if (r3.equals("Vec4") == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ee, code lost:
    
        r27 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f5, code lost:
    
        if (r3.equals("Vec3") == false) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final HashMap<String, AnimatorValue> parseAnimator(JSONArray animators) throws JSONException {
        int i;
        int i2;
        JSONObject jSONObject;
        String str;
        String str2;
        JSONArray jSONArray = animators;
        HashMap<String, AnimatorValue> map = jSONArray != null ? new HashMap<>() : null;
        if (jSONArray != null) {
            int length = jSONArray.length();
            int i3 = 0;
            while (i3 < length) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject == null) {
                    i = length;
                    i2 = i3;
                } else {
                    String strOptString = jSONObjectOptJSONObject.optString("id");
                    String str3 = "name";
                    String strOptString2 = jSONObjectOptJSONObject.optString("name");
                    float fOptDouble = (float) jSONObjectOptJSONObject.optDouble("duration");
                    ArrayList arrayList = new ArrayList();
                    if (jSONObjectOptJSONObject.optJSONArray("animLines") != null) {
                        int length2 = jSONObjectOptJSONObject.getJSONArray("animLines").length();
                        int i4 = 0;
                        while (i4 < length2) {
                            JSONObject jSONObject2 = jSONObjectOptJSONObject.getJSONArray("animLines").getJSONObject(i4);
                            String strOptString3 = jSONObject2.optString("nodeId");
                            String strOptString4 = jSONObject2.optString("key");
                            String strOptString5 = jSONObject2.optString(str3);
                            Intrinsics.checkNotNull(strOptString5);
                            List listSplit$default = StringsKt.split$default((CharSequence) strOptString5, new char[]{'.'}, false, 0, 6, (Object) null);
                            String str4 = (String) listSplit$default.get(0);
                            int i5 = length;
                            if (listSplit$default.size() > 1) {
                                str4 = (String) listSplit$default.get(1);
                            }
                            String str5 = str4;
                            String strOptString6 = jSONObject2.optString("type");
                            int i6 = i3;
                            float fOptDouble2 = (float) jSONObject2.optDouble("lastTime");
                            JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("animKeys");
                            if (jSONObjectOptJSONObject2 != null && strOptString6 != null) {
                                switch (strOptString6.hashCode()) {
                                    case 104431:
                                        jSONObject = jSONObjectOptJSONObject;
                                        str = str3;
                                        if (strOptString6.equals("int")) {
                                            ArrayList<AnimKey> arrayList2 = new ArrayList<>();
                                            parseAnimKey(jSONObjectOptJSONObject2, "value", arrayList2);
                                            Intrinsics.checkNotNull(strOptString3);
                                            Intrinsics.checkNotNull(strOptString4);
                                            Intrinsics.checkNotNull(strOptString6);
                                            arrayList.add(new AnimLine(strOptString3, strOptString4, str5, strOptString6, fOptDouble2, (AnimKey[]) arrayList2.toArray(new AnimKey[0])));
                                            break;
                                        }
                                        break;
                                    case 2662206:
                                        jSONObject = jSONObjectOptJSONObject;
                                        if (!strOptString6.equals("Vec2")) {
                                            str = str3;
                                            break;
                                        } else {
                                            ArrayList<AnimKey> arrayList3 = new ArrayList<>();
                                            if (parseAnimKey(jSONObjectOptJSONObject2, "x", arrayList3)) {
                                                Intrinsics.checkNotNull(strOptString3);
                                                Intrinsics.checkNotNull(strOptString4);
                                                StringBuilder sb = new StringBuilder();
                                                sb.append(str5);
                                                str = str3;
                                                sb.append("**_**x");
                                                String string = sb.toString();
                                                Intrinsics.checkNotNull(strOptString6);
                                                arrayList.add(new AnimLine(strOptString3, strOptString4, string, strOptString6, fOptDouble2, (AnimKey[]) arrayList3.toArray(new AnimKey[0])));
                                            } else {
                                                str = str3;
                                            }
                                            ArrayList<AnimKey> arrayList4 = new ArrayList<>();
                                            if (parseAnimKey(jSONObjectOptJSONObject2, "y", arrayList4)) {
                                                Intrinsics.checkNotNull(strOptString3);
                                                Intrinsics.checkNotNull(strOptString4);
                                                Intrinsics.checkNotNull(strOptString6);
                                                AnimLine animLine = new AnimLine(strOptString3, strOptString4, str5 + "**_**y", strOptString6, fOptDouble2, (AnimKey[]) arrayList4.toArray(new AnimKey[0]));
                                                str2 = strOptString6;
                                                arrayList.add(animLine);
                                            } else {
                                                str2 = strOptString6;
                                            }
                                            if (Intrinsics.areEqual(str2, "Vec3") || Intrinsics.areEqual(str2, "Vec4")) {
                                                ArrayList<AnimKey> arrayList5 = new ArrayList<>();
                                                if (parseAnimKey(jSONObjectOptJSONObject2, "z", arrayList5)) {
                                                    Intrinsics.checkNotNull(strOptString3);
                                                    Intrinsics.checkNotNull(strOptString4);
                                                    Intrinsics.checkNotNull(str2);
                                                    arrayList.add(new AnimLine(strOptString3, strOptString4, str5 + "**_**z", str2, fOptDouble2, (AnimKey[]) arrayList5.toArray(new AnimKey[0])));
                                                }
                                            }
                                            if (Intrinsics.areEqual(str2, "Vec4")) {
                                                ArrayList<AnimKey> arrayList6 = new ArrayList<>();
                                                if (parseAnimKey(jSONObjectOptJSONObject2, "w", arrayList6)) {
                                                    Intrinsics.checkNotNull(strOptString3);
                                                    Intrinsics.checkNotNull(strOptString4);
                                                    Intrinsics.checkNotNull(str2);
                                                    arrayList.add(new AnimLine(strOptString3, strOptString4, str5 + "**_**w", str2, fOptDouble2, (AnimKey[]) arrayList6.toArray(new AnimKey[0])));
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 2662207:
                                        break;
                                    case 2662208:
                                        break;
                                    case 78727453:
                                        break;
                                    case 97526364:
                                        break;
                                    default:
                                        jSONObject = jSONObjectOptJSONObject;
                                        str = str3;
                                        break;
                                }
                            }
                            i4++;
                            length = i5;
                            i3 = i6;
                            jSONObjectOptJSONObject = jSONObject;
                            str3 = str;
                        }
                        i = length;
                        i2 = i3;
                        Intrinsics.checkNotNull(strOptString);
                        Intrinsics.checkNotNull(strOptString2);
                        AnimatorValue animatorValue = new AnimatorValue(strOptString, strOptString2, fOptDouble, (AnimLine[]) arrayList.toArray(new AnimLine[0]));
                        if (map != null) {
                            map.put(strOptString2, animatorValue);
                        }
                    }
                }
                i3 = i2 + 1;
                jSONArray = animators;
                length = i;
            }
        }
        return map;
    }

    private final Layer parseLayer(JSONObject layerJSONObject, boolean isZip, HashMap<String, Object> urlMap, int defaultLayerOrder) throws JSONException {
        HashMap<String, PassParams[]> params;
        boolean zOptBoolean = layerJSONObject.optBoolean("enableBlend");
        boolean zOptBoolean2 = layerJSONObject.optBoolean(XmlReader.VALUE_ENABLE);
        int iOptInt = layerJSONObject.optInt("blendSfactor");
        int iOptInt2 = layerJSONObject.optInt("blendDfactor");
        int iOptInt3 = layerJSONObject.optInt("order", defaultLayerOrder);
        JSONArray jSONArrayOptJSONArray = layerJSONObject.optJSONArray("render");
        RendPass[] renders = jSONArrayOptJSONArray != null ? parseRenders(jSONArrayOptJSONArray, isZip, urlMap) : null;
        JSONObject jSONObjectOptJSONObject = layerJSONObject.optJSONObject(Constants.EXTRA_PARAMS);
        if (jSONObjectOptJSONObject != null) {
            Intrinsics.checkNotNull(renders);
            params = parseParams(jSONObjectOptJSONObject, renders);
        } else {
            params = null;
        }
        JSONArray jSONArrayOptJSONArray2 = layerJSONObject.optJSONArray("animators");
        HashMap<String, AnimatorValue> animator = jSONArrayOptJSONArray2 != null ? parseAnimator(jSONArrayOptJSONArray2) : null;
        Intrinsics.checkNotNull(renders);
        return new Layer(renders, params, animator, zOptBoolean, zOptBoolean2, iOptInt, iOptInt2, iOptInt3);
    }

    public static /* synthetic */ Layer parseLayer$default(COEParse cOEParse, JSONObject jSONObject, boolean z, HashMap map, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 0;
        }
        return cOEParse.parseLayer(jSONObject, z, map, i);
    }

    private final HashMap<String, PassParams[]> parseParams(JSONObject params, RendPass[] rendPassArray) throws JSONException {
        Iterator<String> itKeys;
        String str;
        Iterator<String> it;
        JSONArray jSONArray;
        JSONObject jSONObject;
        Iterator<String> it2;
        String str2;
        Float[] fArr;
        IntRange intRangeUntil;
        JSONObject jSONObject2 = params;
        HashMap map = jSONObject2 != null ? new HashMap() : null;
        if (jSONObject2 != null && (itKeys = jSONObject2.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONArray jSONArray2 = jSONObject2.getJSONArray(next);
                ArrayList arrayList = new ArrayList();
                int length = jSONArray2.length();
                for (int i = 0; i < length; i++) {
                    ArrayList arrayList2 = new ArrayList();
                    JSONObject jSONObject3 = jSONArray2.getJSONObject(i);
                    Iterator<String> itKeys2 = jSONObject3.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                    while (itKeys2.hasNext()) {
                        String next2 = itKeys2.next();
                        try {
                            Uniform uniform = rendPassArray[i].getUniforms().get(next2);
                            String type = uniform != null ? uniform.getType() : null;
                            JSONObject jSONObject4 = jSONObject3.getJSONObject(next2);
                            int iOptInt = jSONObject4.optInt("delay");
                            long jOptLong = jSONObject4.optLong("duration");
                            JSONArray jSONArrayOptJSONArray = jSONObject4.optJSONArray("bezier");
                            boolean z = true;
                            if (jSONArrayOptJSONArray != null) {
                                str2 = next2;
                                try {
                                    it = itKeys;
                                    try {
                                        intRangeUntil = RangesKt.until(0, jSONArrayOptJSONArray.length());
                                        jSONArray = jSONArray2;
                                    } catch (JSONException e) {
                                        e = e;
                                        jSONArray = jSONArray2;
                                        jSONObject = jSONObject3;
                                        it2 = itKeys2;
                                        str = str2;
                                        Log.e("COE_LOGGER", this.TAG + "=>Error parsing JSON for uniform " + str, e);
                                        itKeys = it;
                                        jSONArray2 = jSONArray;
                                        jSONObject3 = jSONObject;
                                        itKeys2 = it2;
                                    } catch (Exception e2) {
                                        e = e2;
                                        jSONArray = jSONArray2;
                                        jSONObject = jSONObject3;
                                        it2 = itKeys2;
                                        str = str2;
                                        Log.e("COE_LOGGER", this.TAG + "=>Error processing uniform " + str, e);
                                        itKeys = it;
                                        jSONArray2 = jSONArray;
                                        jSONObject3 = jSONObject;
                                        itKeys2 = it2;
                                    }
                                } catch (JSONException e3) {
                                    e = e3;
                                    it = itKeys;
                                } catch (Exception e4) {
                                    e = e4;
                                    it = itKeys;
                                }
                                try {
                                    ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
                                    Iterator<Integer> it3 = intRangeUntil.iterator();
                                    while (it3.hasNext()) {
                                        jSONObject = jSONObject3;
                                        it2 = itKeys2;
                                        try {
                                            arrayList3.add(Float.valueOf((float) jSONArrayOptJSONArray.getDouble(((IntIterator) it3).nextInt())));
                                            jSONObject3 = jSONObject;
                                            itKeys2 = it2;
                                        } catch (JSONException e5) {
                                            e = e5;
                                            str = str2;
                                            Log.e("COE_LOGGER", this.TAG + "=>Error parsing JSON for uniform " + str, e);
                                            itKeys = it;
                                            jSONArray2 = jSONArray;
                                            jSONObject3 = jSONObject;
                                            itKeys2 = it2;
                                        } catch (Exception e6) {
                                            e = e6;
                                            str = str2;
                                            Log.e("COE_LOGGER", this.TAG + "=>Error processing uniform " + str, e);
                                            itKeys = it;
                                            jSONArray2 = jSONArray;
                                            jSONObject3 = jSONObject;
                                            itKeys2 = it2;
                                        }
                                    }
                                    jSONObject = jSONObject3;
                                    it2 = itKeys2;
                                    fArr = (Float[]) arrayList3.toArray(new Float[0]);
                                } catch (JSONException e7) {
                                    e = e7;
                                    jSONObject = jSONObject3;
                                    it2 = itKeys2;
                                    str = str2;
                                    Log.e("COE_LOGGER", this.TAG + "=>Error parsing JSON for uniform " + str, e);
                                    itKeys = it;
                                    jSONArray2 = jSONArray;
                                    jSONObject3 = jSONObject;
                                    itKeys2 = it2;
                                } catch (Exception e8) {
                                    e = e8;
                                    jSONObject = jSONObject3;
                                    it2 = itKeys2;
                                    str = str2;
                                    Log.e("COE_LOGGER", this.TAG + "=>Error processing uniform " + str, e);
                                    itKeys = it;
                                    jSONArray2 = jSONArray;
                                    jSONObject3 = jSONObject;
                                    itKeys2 = it2;
                                }
                            } else {
                                str2 = next2;
                                it = itKeys;
                                jSONArray = jSONArray2;
                                jSONObject = jSONObject3;
                                it2 = itKeys2;
                                fArr = new Float[]{Float.valueOf(0.3f), Float.valueOf(0.0f), Float.valueOf(0.1f), Float.valueOf(1.0f)};
                            }
                            Float[] fArr2 = fArr;
                            Intrinsics.checkNotNull(jSONObject4);
                            Object[] uniformValue = parseUniformValue(type, jSONObject4);
                            if (uniformValue.length != 0) {
                                z = false;
                            }
                            if (!z && type != null) {
                                Intrinsics.checkNotNull(str2);
                                UniformValue uniformValue2 = new UniformValue(str2, type, uniformValue, iOptInt, jOptLong, fArr2);
                                str = str2;
                                try {
                                    arrayList2.add(uniformValue2);
                                } catch (JSONException e9) {
                                    e = e9;
                                    Log.e("COE_LOGGER", this.TAG + "=>Error parsing JSON for uniform " + str, e);
                                    itKeys = it;
                                    jSONArray2 = jSONArray;
                                    jSONObject3 = jSONObject;
                                    itKeys2 = it2;
                                } catch (Exception e10) {
                                    e = e10;
                                    Log.e("COE_LOGGER", this.TAG + "=>Error processing uniform " + str, e);
                                    itKeys = it;
                                    jSONArray2 = jSONArray;
                                    jSONObject3 = jSONObject;
                                    itKeys2 = it2;
                                }
                            }
                        } catch (JSONException e11) {
                            e = e11;
                            str = next2;
                            it = itKeys;
                            jSONArray = jSONArray2;
                            jSONObject = jSONObject3;
                            it2 = itKeys2;
                        } catch (Exception e12) {
                            e = e12;
                            str = next2;
                            it = itKeys;
                            jSONArray = jSONArray2;
                            jSONObject = jSONObject3;
                            it2 = itKeys2;
                        }
                        itKeys = it;
                        jSONArray2 = jSONArray;
                        jSONObject3 = jSONObject;
                        itKeys2 = it2;
                    }
                    arrayList.add(new PassParams((UniformValue[]) arrayList2.toArray(new UniformValue[0])));
                }
                Iterator<String> it4 = itKeys;
                if (map != null) {
                    Intrinsics.checkNotNull(next);
                    map.put(next, arrayList.toArray(new PassParams[0]));
                }
                jSONObject2 = params;
                itKeys = it4;
            }
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0248  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final RendPass parseRender(JSONObject renderJSONObject, boolean isZip, HashMap<String, Object> urlMap, int defaultOrder) throws JSONException {
        StatusAnim[] statusAnimArr;
        int i;
        float f;
        StatusAnim[] statusAnimArr2;
        float f2;
        float f3;
        float f4;
        float f5;
        Object obj;
        int i2;
        int i3;
        Object objOptString;
        Object obj2;
        String strOptString = renderJSONObject.optString("vs");
        String strOptString2 = renderJSONObject.optString("fs");
        int iOptInt = renderJSONObject.optInt("order", defaultOrder);
        JSONArray jSONArrayOptJSONArray = renderJSONObject.optJSONArray("uniforms");
        JSONArray jSONArrayOptJSONArray2 = renderJSONObject.optJSONArray("status");
        HashMap map = new HashMap();
        String str = "type";
        if (jSONArrayOptJSONArray2 != null) {
            int length = jSONArrayOptJSONArray2.length();
            statusAnimArr = new StatusAnim[length];
            int i4 = 0;
            while (i4 < length) {
                JSONObject jSONObject = jSONArrayOptJSONArray2.getJSONObject(i4);
                String strOptString3 = jSONObject.optString("name");
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("anims");
                int length2 = jSONArrayOptJSONArray3.length();
                Anim[] animArr = new Anim[length2];
                JSONArray jSONArray = jSONArrayOptJSONArray2;
                int i5 = 0;
                while (i5 < length2) {
                    String str2 = strOptString;
                    JSONObject jSONObject2 = jSONArrayOptJSONArray3.getJSONObject(i5);
                    String strOptString4 = jSONObject2.optString("uniformName");
                    String strOptString5 = jSONObject2.optString("type");
                    int i6 = i5;
                    JSONArray jSONArrayOptJSONArray4 = jSONObject2.optJSONArray("beizer");
                    Object objOpt = jSONObject2.opt("value");
                    String str3 = strOptString2;
                    long jOptLong = jSONObject2.optLong("duration");
                    int length3 = jSONArrayOptJSONArray4.length();
                    Float[] fArr = new Float[length3];
                    int i7 = 0;
                    while (i7 < length3) {
                        fArr[i7] = Float.valueOf((float) jSONArrayOptJSONArray4.getDouble(i7));
                        i7++;
                        length = length;
                        jSONArrayOptJSONArray3 = jSONArrayOptJSONArray3;
                    }
                    Intrinsics.checkNotNull(strOptString4);
                    Intrinsics.checkNotNull(strOptString5);
                    Intrinsics.checkNotNull(objOpt);
                    animArr[i6] = new Anim(strOptString4, strOptString5, fArr, objOpt, jOptLong);
                    i5 = i6 + 1;
                    strOptString = str2;
                    strOptString2 = str3;
                }
                Intrinsics.checkNotNull(strOptString3);
                statusAnimArr[i4] = new StatusAnim(strOptString3, animArr);
                i4++;
                jSONArrayOptJSONArray2 = jSONArray;
            }
        } else {
            statusAnimArr = null;
        }
        String str4 = strOptString;
        String str5 = strOptString2;
        if (jSONArrayOptJSONArray != null) {
            int length4 = jSONArrayOptJSONArray.length();
            int i8 = 0;
            while (i8 < length4) {
                JSONObject jSONObject3 = jSONArrayOptJSONArray.getJSONObject(i8);
                String strOptString6 = jSONObject3.optString("uniformName");
                String strOptString7 = jSONObject3.optString(str);
                int iOptInt2 = jSONObject3.optInt("width");
                int iOptInt3 = jSONObject3.optInt(DBTableConstants.DBFamilyMemberInfoTable.HEIGHT);
                float fOptDouble = (float) jSONObject3.optDouble("x");
                int i9 = length4;
                JSONArray jSONArray2 = jSONArrayOptJSONArray;
                float fOptDouble2 = (float) jSONObject3.optDouble("y");
                String str6 = str;
                int i10 = i8;
                float fOptDouble3 = (float) jSONObject3.optDouble("z");
                float fOptDouble4 = (float) jSONObject3.optDouble("w");
                int iOptInt4 = jSONObject3.optInt("format", 0);
                boolean zOptBoolean = jSONObject3.optBoolean("flip", true);
                int iOptInt5 = jSONObject3.optInt("wrapMode");
                String strOptString8 = jSONObject3.optString("mediaType");
                if (strOptString7 != null) {
                    int iHashCode = strOptString7.hashCode();
                    i = iOptInt5;
                    if (iHashCode != 104431) {
                        f = fOptDouble3;
                        if (iHashCode != 65290051) {
                            if (iHashCode == 246836475 && strOptString7.equals("Texture")) {
                                if (isZip) {
                                    String strOptString9 = jSONObject3.optString("value");
                                    if (strOptString9 != null) {
                                        Intrinsics.checkNotNull(strOptString9);
                                        obj2 = null;
                                        if (StringsKt.startsWith$default(strOptString9, "url://id/", false, 2, (Object) null)) {
                                            Intrinsics.checkNotNull(strOptString9);
                                            String strSubstring = strOptString9.substring(9);
                                            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                                            objOptString = urlMap.get(strSubstring);
                                        }
                                    } else {
                                        obj2 = null;
                                    }
                                    f2 = fOptDouble4;
                                    obj = obj2;
                                    statusAnimArr2 = statusAnimArr;
                                    f5 = fOptDouble;
                                    f4 = fOptDouble2;
                                    f3 = f;
                                    if (Intrinsics.areEqual(strOptString7, "FBO")) {
                                        i2 = iOptInt2;
                                        i3 = iOptInt3;
                                    } else {
                                        i2 = iOptInt2 == 0 ? 100 : iOptInt2;
                                        i3 = iOptInt3 == 0 ? 100 : iOptInt3;
                                    }
                                    Intrinsics.checkNotNull(strOptString6);
                                    Intrinsics.checkNotNull(strOptString7);
                                    Integer numValueOf = Integer.valueOf(i);
                                    Intrinsics.checkNotNull(strOptString8);
                                    map.put(strOptString6, new Uniform(strOptString6, strOptString7, obj, f5, f4, f3, f2, i2, i3, iOptInt4, zOptBoolean, numValueOf, strOptString8));
                                    i8 = i10 + 1;
                                    statusAnimArr = statusAnimArr2;
                                    jSONArrayOptJSONArray = jSONArray2;
                                    length4 = i9;
                                    str = str6;
                                } else {
                                    objOptString = jSONObject3.optString("value");
                                }
                                obj = objOptString;
                                f2 = fOptDouble4;
                                statusAnimArr2 = statusAnimArr;
                                f5 = fOptDouble;
                                f4 = fOptDouble2;
                                f3 = f;
                                if (Intrinsics.areEqual(strOptString7, "FBO")) {
                                }
                                Intrinsics.checkNotNull(strOptString6);
                                Intrinsics.checkNotNull(strOptString7);
                                Integer numValueOf2 = Integer.valueOf(i);
                                Intrinsics.checkNotNull(strOptString8);
                                map.put(strOptString6, new Uniform(strOptString6, strOptString7, obj, f5, f4, f3, f2, i2, i3, iOptInt4, zOptBoolean, numValueOf2, strOptString8));
                                i8 = i10 + 1;
                                statusAnimArr = statusAnimArr2;
                                jSONArrayOptJSONArray = jSONArray2;
                                length4 = i9;
                                str = str6;
                            }
                        } else if (strOptString7.equals("Color")) {
                            float fOptDouble5 = (float) jSONObject3.optDouble("x");
                            statusAnimArr2 = statusAnimArr;
                            float fOptDouble6 = (float) jSONObject3.optDouble("y");
                            float fOptDouble7 = (float) jSONObject3.optDouble("z");
                            float fOptDouble8 = (float) jSONObject3.optDouble("w");
                            f3 = fOptDouble7;
                            f2 = fOptDouble8;
                            obj = new Float[]{Float.valueOf(fOptDouble5), Float.valueOf(fOptDouble6), Float.valueOf(fOptDouble7), Float.valueOf(fOptDouble8)};
                            f4 = fOptDouble6;
                            f5 = fOptDouble5;
                            if (Intrinsics.areEqual(strOptString7, "FBO")) {
                            }
                            Intrinsics.checkNotNull(strOptString6);
                            Intrinsics.checkNotNull(strOptString7);
                            Integer numValueOf22 = Integer.valueOf(i);
                            Intrinsics.checkNotNull(strOptString8);
                            map.put(strOptString6, new Uniform(strOptString6, strOptString7, obj, f5, f4, f3, f2, i2, i3, iOptInt4, zOptBoolean, numValueOf22, strOptString8));
                            i8 = i10 + 1;
                            statusAnimArr = statusAnimArr2;
                            jSONArrayOptJSONArray = jSONArray2;
                            length4 = i9;
                            str = str6;
                        }
                        obj = objValueOf;
                        f2 = fOptDouble4;
                        f5 = fOptDouble;
                        f4 = fOptDouble2;
                        f3 = f;
                        if (Intrinsics.areEqual(strOptString7, "FBO")) {
                        }
                        Intrinsics.checkNotNull(strOptString6);
                        Intrinsics.checkNotNull(strOptString7);
                        Integer numValueOf222 = Integer.valueOf(i);
                        Intrinsics.checkNotNull(strOptString8);
                        map.put(strOptString6, new Uniform(strOptString6, strOptString7, obj, f5, f4, f3, f2, i2, i3, iOptInt4, zOptBoolean, numValueOf222, strOptString8));
                        i8 = i10 + 1;
                        statusAnimArr = statusAnimArr2;
                        jSONArrayOptJSONArray = jSONArray2;
                        length4 = i9;
                        str = str6;
                    } else {
                        f = fOptDouble3;
                        statusAnimArr2 = statusAnimArr;
                        Object objValueOf = !strOptString7.equals("int") ? Float.valueOf((float) jSONObject3.optDouble("value")) : Integer.valueOf(jSONObject3.optInt("value", 0));
                        obj = objValueOf;
                        f2 = fOptDouble4;
                        f5 = fOptDouble;
                        f4 = fOptDouble2;
                        f3 = f;
                        if (Intrinsics.areEqual(strOptString7, "FBO")) {
                        }
                        Intrinsics.checkNotNull(strOptString6);
                        Intrinsics.checkNotNull(strOptString7);
                        Integer numValueOf2222 = Integer.valueOf(i);
                        Intrinsics.checkNotNull(strOptString8);
                        map.put(strOptString6, new Uniform(strOptString6, strOptString7, obj, f5, f4, f3, f2, i2, i3, iOptInt4, zOptBoolean, numValueOf2222, strOptString8));
                        i8 = i10 + 1;
                        statusAnimArr = statusAnimArr2;
                        jSONArrayOptJSONArray = jSONArray2;
                        length4 = i9;
                        str = str6;
                    }
                } else {
                    i = iOptInt5;
                    f = fOptDouble3;
                }
                statusAnimArr2 = statusAnimArr;
                obj = objValueOf;
                f2 = fOptDouble4;
                f5 = fOptDouble;
                f4 = fOptDouble2;
                f3 = f;
                if (Intrinsics.areEqual(strOptString7, "FBO")) {
                }
                Intrinsics.checkNotNull(strOptString6);
                Intrinsics.checkNotNull(strOptString7);
                Integer numValueOf22222 = Integer.valueOf(i);
                Intrinsics.checkNotNull(strOptString8);
                map.put(strOptString6, new Uniform(strOptString6, strOptString7, obj, f5, f4, f3, f2, i2, i3, iOptInt4, zOptBoolean, numValueOf22222, strOptString8));
                i8 = i10 + 1;
                statusAnimArr = statusAnimArr2;
                jSONArrayOptJSONArray = jSONArray2;
                length4 = i9;
                str = str6;
            }
        }
        Intrinsics.checkNotNull(str4);
        Intrinsics.checkNotNull(str5);
        return new RendPass(str4, str5, iOptInt, map, statusAnimArr);
    }

    public static /* synthetic */ RendPass parseRender$default(COEParse cOEParse, JSONObject jSONObject, boolean z, HashMap map, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 0;
        }
        return cOEParse.parseRender(jSONObject, z, map, i);
    }

    private final RendPass[] parseRenders(JSONArray rendersJSONArray, boolean isZip, HashMap<String, Object> urlMap) throws JSONException {
        int length = rendersJSONArray.length();
        RendPass[] rendPassArr = new RendPass[length];
        int i = 0;
        int i2 = 0;
        while (i < length) {
            JSONObject jSONObject = rendersJSONArray.getJSONObject(i);
            Intrinsics.checkNotNull(jSONObject);
            rendPassArr[i] = parseRender(jSONObject, isZip, urlMap, i2);
            i++;
            i2++;
        }
        return rendPassArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0023, code lost:
    
        if (r7.equals("Range") == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0034, code lost:
    
        return new java.lang.Object[]{java.lang.Float.valueOf((float) r8.getDouble("value"))};
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0019, code lost:
    
        if (r7.equals(androidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_FLOAT) == false) goto L39;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final Object[] parseUniformValue(String type, JSONObject paramJSON) throws JSONException {
        if (type != null) {
            switch (type.hashCode()) {
                case 104431:
                    if (type.equals("int")) {
                        return new Object[]{Integer.valueOf(paramJSON.getInt("value"))};
                    }
                    break;
                case 2662206:
                    if (type.equals("Vec2")) {
                        JSONArray jSONArray = paramJSON.getJSONArray("value");
                        return new Object[]{Float.valueOf((float) jSONArray.getDouble(0)), Float.valueOf((float) jSONArray.getDouble(1))};
                    }
                    break;
                case 2662207:
                    if (type.equals("Vec3")) {
                        JSONArray jSONArray2 = paramJSON.getJSONArray("value");
                        return new Object[]{Float.valueOf((float) jSONArray2.getDouble(0)), Float.valueOf((float) jSONArray2.getDouble(1)), Float.valueOf((float) jSONArray2.getDouble(2))};
                    }
                    break;
                case 2662208:
                    if (type.equals("Vec4")) {
                        JSONArray jSONArray3 = paramJSON.getJSONArray("value");
                        return new Object[]{Float.valueOf((float) jSONArray3.getDouble(0)), Float.valueOf((float) jSONArray3.getDouble(1)), Float.valueOf((float) jSONArray3.getDouble(2)), Float.valueOf((float) jSONArray3.getDouble(3))};
                    }
                    break;
                case 65290051:
                    if (type.equals("Color")) {
                        JSONArray jSONArray4 = paramJSON.getJSONArray("value");
                        return new Object[]{Float.valueOf((float) jSONArray4.getDouble(0)), Float.valueOf((float) jSONArray4.getDouble(1)), Float.valueOf((float) jSONArray4.getDouble(2)), Float.valueOf((float) jSONArray4.getDouble(3))};
                    }
                    break;
                case 78727453:
                    break;
                case 97526364:
                    break;
            }
        }
        return new Object[0];
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    @NotNull
    public final COEData parse(@NotNull byte[] contentBytes, boolean isZip) throws JSONException {
        int i;
        JSONArray jSONArray;
        Layer layer;
        Intrinsics.checkNotNullParameter(contentBytes, "contentBytes");
        Trace.beginSection("parseProtocl");
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap<String, Object> map = new HashMap<>();
        String str = "";
        if (isZip) {
            ZipInputStream zipInputStream = new ZipInputStream(new ByteArrayInputStream(contentBytes));
            while (true) {
                try {
                    ZipEntry nextEntry = zipInputStream.getNextEntry();
                    if (nextEntry == null) {
                        break;
                    }
                    if (!nextEntry.isDirectory()) {
                        String name = nextEntry.getName();
                        if (Intrinsics.areEqual("data", name)) {
                            StringBuilder sb = new StringBuilder();
                            byte[] bArr = new byte[CacheDataSink.DEFAULT_BUFFER_SIZE];
                            while (true) {
                                int i2 = zipInputStream.read(bArr);
                                if (i2 <= 0) {
                                    break;
                                }
                                Charset UTF_8 = StandardCharsets.UTF_8;
                                Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                                sb.append(new String(bArr, 0, i2, UTF_8));
                            }
                            String string = sb.toString();
                            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            String strSubstring = string.substring(2);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                            byte[] bArrDecode = Base64.decode(strSubstring, 0);
                            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
                            str = StringsKt.decodeToString(bArrDecode);
                        } else if (((int) nextEntry.getSize()) != 0) {
                            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect((int) nextEntry.getSize());
                            Channels.newChannel(zipInputStream).read(byteBufferAllocateDirect);
                            Intrinsics.checkNotNull(name);
                            Intrinsics.checkNotNull(byteBufferAllocateDirect);
                            map.put(name, byteBufferAllocateDirect);
                        }
                    }
                    zipInputStream.closeEntry();
                } finally {
                }
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(zipInputStream, null);
        }
        if (!isZip) {
            str = new String(contentBytes, Charsets.UTF_8);
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("name");
        int iOptInt = jSONObject.optInt("v");
        int iOptInt2 = jSONObject.optInt("mV");
        long jOptLong = jSONObject.optLong("cT");
        long jOptLong2 = jSONObject.optLong("coeV");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("render");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(Constants.EXTRA_PARAMS);
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("animators");
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("layers");
        int length = jSONArrayOptJSONArray != null ? 1 : 0;
        if (jSONArrayOptJSONArray3 != null) {
            length += jSONArrayOptJSONArray3.length();
        }
        Layer[] layerArr = new Layer[length];
        int i3 = 0;
        int i4 = 0;
        while (i4 < length) {
            if (i4 != 0 || jSONArrayOptJSONArray == null) {
                i = length;
                Intrinsics.checkNotNull(jSONArrayOptJSONArray3);
                JSONObject jSONObject2 = jSONArrayOptJSONArray3.getJSONObject(i4);
                jSONArray = jSONArrayOptJSONArray2;
                Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
                layer = parseLayer(jSONObject2, isZip, map, i3);
                i3++;
            } else {
                i = length;
                RendPass[] renders = parseRenders(jSONArrayOptJSONArray, isZip, map);
                layer = new Layer(renders, parseParams(jSONObjectOptJSONObject, renders), parseAnimator(jSONArrayOptJSONArray2), false, true, 770, 771, 0);
                jSONArray = jSONArrayOptJSONArray2;
            }
            layerArr[i4] = layer;
            i4++;
            jSONArrayOptJSONArray2 = jSONArray;
            length = i;
        }
        map.clear();
        Log.d("COE_LOGGER", this.TAG + "=>parse time: " + (System.currentTimeMillis() - jCurrentTimeMillis));
        t5l.Companion companion = t5l.INSTANCE;
        Intrinsics.checkNotNull(strOptString);
        un7 un7VarA = companion.a(strOptString);
        if (un7VarA != null) {
            un7VarA.a(strOptString);
            un7VarA.b(contentBytes.length);
            un7VarA.c((int) (System.currentTimeMillis() - jCurrentTimeMillis));
        }
        Trace.endSection();
        return new COEData(strOptString, iOptInt, iOptInt2, jOptLong, jOptLong2, layerArr);
    }
}

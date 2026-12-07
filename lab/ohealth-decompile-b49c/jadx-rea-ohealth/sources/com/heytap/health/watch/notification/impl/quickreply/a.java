package com.heytap.health.watch.notification.impl.quickreply;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.watch.notification.impl.quickreply.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00112\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J#\u0010\u0018\u001a\u00020\u0016*\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001b\u001a\u00020\u001a*\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001d\u001a\u00020\u0004*\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/heytap/health/watch/notification/impl/quickreply/a;", "", "<init>", "()V", "", "json", "Lcom/heytap/health/watch/notification/impl/quickreply/b;", "e", "(Ljava/lang/String;)Lcom/heytap/health/watch/notification/impl/quickreply/b;", "Lcom/google/gson/JsonArray;", "f", "(Ljava/lang/String;)Lcom/google/gson/JsonArray;", "Lcom/google/gson/JsonObject;", "obj", "", "d", "(Lcom/google/gson/JsonObject;)Z", "Lcom/heytap/health/watch/notification/impl/quickreply/QuickReplyItem;", "g", "(Lcom/google/gson/JsonObject;)Lcom/heytap/health/watch/notification/impl/quickreply/QuickReplyItem;", CmcdData.STREAMING_FORMAT_HLS, "key", "", "defaultValue", "b", "(Lcom/google/gson/JsonObject;Ljava/lang/String;J)J", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/google/gson/JsonObject;Ljava/lang/String;I)I", "c", "(Lcom/google/gson/JsonObject;Ljava/lang/String;)Ljava/lang/String;", "device_notification_impl2_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQuickReplyItemJsonMigration.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QuickReplyItemJsonMigration.kt\ncom/heytap/health/watch/notification/impl/quickreply/QuickReplyItemJsonMigration\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,138:1\n1617#2,9:139\n1869#2:148\n1870#2:151\n1626#2:152\n1740#2,3:153\n1617#2,9:156\n1869#2:165\n1870#2:167\n1626#2:168\n1761#2,3:169\n1617#2,9:172\n1869#2:181\n1870#2:183\n1626#2:184\n1761#2,3:185\n774#2:188\n865#2,2:189\n774#2:191\n865#2,2:192\n1563#2:194\n1634#2,3:195\n295#2,2:198\n1#3:149\n1#3:150\n1#3:166\n1#3:182\n*S KotlinDebug\n*F\n+ 1 QuickReplyItemJsonMigration.kt\ncom/heytap/health/watch/notification/impl/quickreply/QuickReplyItemJsonMigration\n*L\n25#1:139,9\n25#1:148\n25#1:151\n25#1:152\n32#1:153,3\n33#1:156,9\n33#1:165\n33#1:167\n33#1:168\n34#1:169,3\n40#1:172,9\n40#1:181\n40#1:183\n40#1:184\n41#1:185,3\n42#1:188\n42#1:189,2\n91#1:191\n91#1:192,2\n92#1:194\n92#1:195,3\n101#1:198,2\n25#1:150\n33#1:166\n40#1:182\n*E\n"})
/* loaded from: classes2.dex */
public final class a {

    @NotNull
    public static final a a = new a();

    public final int a(JsonObject jsonObject, String str, int i) {
        JsonElement jsonElement = jsonObject.get(str);
        return (jsonElement != null && jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isNumber()) ? jsonElement.getAsInt() : i;
    }

    public final long b(JsonObject jsonObject, String str, long j) {
        JsonElement jsonElement = jsonObject.get(str);
        return (jsonElement != null && jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isNumber()) ? jsonElement.getAsLong() : j;
    }

    public final String c(JsonObject jsonObject, String str) {
        JsonElement jsonElement = jsonObject.get(str);
        if (jsonElement == null || !jsonElement.isJsonPrimitive() || !jsonElement.getAsJsonPrimitive().isString()) {
            return "";
        }
        String asString = jsonElement.getAsString();
        Intrinsics.checkNotNull(asString);
        return asString;
    }

    public final boolean d(JsonObject obj) {
        return obj.has("id") || obj.has("type") || obj.has("termId") || obj.has(DataCollection.CONTENT);
    }

    @NotNull
    public final b e(@NotNull String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        JsonArray jsonArrayF = f(json);
        if (jsonArrayF != null && jsonArrayF.size() != 0) {
            IntRange intRangeUntil = RangesKt.until(0, jsonArrayF.size());
            ArrayList arrayList = new ArrayList();
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                JsonElement jsonElement = jsonArrayF.get(((IntIterator) it).nextInt());
                if (!jsonElement.isJsonObject()) {
                    jsonElement = null;
                }
                JsonObject asJsonObject = jsonElement != null ? jsonElement.getAsJsonObject() : null;
                if (asJsonObject != null) {
                    arrayList.add(asJsonObject);
                }
            }
            if (arrayList.isEmpty()) {
                return b.c.a;
            }
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    if (!a.d((JsonObject) it2.next())) {
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            QuickReplyItem quickReplyItemH = a.h((JsonObject) it3.next());
                            if (quickReplyItemH != null) {
                                arrayList2.add(quickReplyItemH);
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            Iterator it4 = arrayList2.iterator();
                            while (it4.hasNext()) {
                                if (((QuickReplyItem) it4.next()).isDisplayable()) {
                                    ArrayList arrayList3 = new ArrayList();
                                    for (Object obj : arrayList2) {
                                        if (((QuickReplyItem) obj).isDisplayable()) {
                                            arrayList3.add(obj);
                                        }
                                    }
                                    return new b.Rewritten(arrayList3);
                                }
                            }
                        }
                        return b.c.a;
                    }
                }
            }
            ArrayList arrayList4 = new ArrayList();
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                QuickReplyItem quickReplyItemG = a.g((JsonObject) it5.next());
                if (quickReplyItemG != null) {
                    arrayList4.add(quickReplyItemG);
                }
            }
            if (!arrayList4.isEmpty()) {
                Iterator it6 = arrayList4.iterator();
                while (it6.hasNext()) {
                    if (((QuickReplyItem) it6.next()).isDisplayable()) {
                        return new b.KeepAsIs(arrayList4);
                    }
                }
            }
            return b.c.a;
        }
        return b.c.a;
    }

    public final JsonArray f(String json) {
        try {
            JsonElement string = JsonParser.parseString(json);
            if (string.isJsonArray()) {
                return string.getAsJsonArray();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final QuickReplyItem g(JsonObject obj) {
        try {
            return new QuickReplyItem(b(obj, "id", System.currentTimeMillis()), a(obj, "type", 1), a(obj, "termId", 0), c(obj, DataCollection.CONTENT));
        } catch (Exception unused) {
            return null;
        }
    }

    public final QuickReplyItem h(JsonObject obj) {
        Object next;
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, JsonElement>> it = obj.entrySet().iterator();
        String asString = "";
        while (it.hasNext()) {
            JsonElement value = it.next().getValue();
            if (value.isJsonPrimitive()) {
                JsonPrimitive asJsonPrimitive = value.getAsJsonPrimitive();
                if (asJsonPrimitive.isString()) {
                    asString = asJsonPrimitive.getAsString();
                    Intrinsics.checkNotNullExpressionValue(asString, "getAsString(...)");
                } else if (asJsonPrimitive.isNumber()) {
                    arrayList.add(Long.valueOf(asJsonPrimitive.getAsLong()));
                }
            }
        }
        if (arrayList.isEmpty() && StringsKt.isBlank(asString)) {
            return null;
        }
        Long l = (Long) CollectionsKt.maxOrNull((Iterable) arrayList);
        long jLongValue = l != null ? l.longValue() : System.currentTimeMillis();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            long jLongValue2 = ((Number) obj2).longValue();
            if (jLongValue2 != jLongValue && 0 <= jLongValue2 && jLongValue2 < 16) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Integer.valueOf((int) ((Number) it2.next()).longValue()));
        }
        if (!StringsKt.isBlank(asString)) {
            return new QuickReplyItem(jLongValue, 1, 0, asString);
        }
        Iterator it3 = arrayList3.iterator();
        while (true) {
            if (!it3.hasNext()) {
                next = null;
                break;
            }
            next = it3.next();
            int iIntValue = ((Number) next).intValue();
            if (1 <= iIntValue && iIntValue < 9) {
                break;
            }
        }
        Integer num = (Integer) next;
        if (num != null) {
            return new QuickReplyItem(jLongValue, 0, num.intValue(), null, 8, null);
        }
        return null;
    }
}

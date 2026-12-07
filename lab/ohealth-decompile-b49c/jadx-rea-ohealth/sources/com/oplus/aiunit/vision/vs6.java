package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/vs6;", "", "<init>", "()V", "", "providerId", "Lcom/oplus/aiunit/vision/ts6;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Lcom/oplus/aiunit/vision/ts6;", "", "b", "Ljava/util/List;", "getEntries", "()Ljava/util/List;", "entries", "lib-face-kit_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEditWidgetDataMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditWidgetDataMap.kt\ncom/heytap/facekit/api/model/editwidget/EditWidgetDataMap\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,36:1\n288#2,2:37\n1549#2:39\n1620#2,3:40\n*S KotlinDebug\n*F\n+ 1 EditWidgetDataMap.kt\ncom/heytap/facekit/api/model/editwidget/EditWidgetDataMap\n*L\n34#1:37,2\n21#1:39\n21#1:40,3\n*E\n"})
/* loaded from: classes8.dex */
public final class vs6 {

    @NotNull
    public static final vs6 a = new vs6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<EditWidgetDataEntry> entries;

    static {
        List<EditWidgetDataEntry> listB = us6.a.b();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listB, 10));
        for (EditWidgetDataEntry editWidgetDataEntry : listB) {
            arrayList.add(new EditWidgetDataEntry(editWidgetDataEntry.getProviderId(), editWidgetDataEntry.getName(), editWidgetDataEntry.getWidget(), editWidgetDataEntry.getUuidDomestic(), editWidgetDataEntry.getUuidAbroad(), editWidgetDataEntry.getClickEn()));
        }
        entries = arrayList;
    }

    @Nullable
    public final EditWidgetDataEntry a(int providerId) {
        Object next;
        Iterator<T> it = entries.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((EditWidgetDataEntry) next).getProviderId() == providerId) {
                break;
            }
        }
        return (EditWidgetDataEntry) next;
    }
}

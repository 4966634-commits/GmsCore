package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.core.data.SimpleUnitInfo;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B)\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b¢\u0006\u0004\b\u0004\u0010\nB!\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u0004\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0010R&\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0006j\b\u0012\u0004\u0012\u00020\u0007`\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u001a\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001c¨\u0006 "}, d2 = {"Lcom/oplus/aiunit/vision/yo5;", "", "", "detectName", "<init>", "(Ljava/lang/String;)V", "Ljava/util/ArrayList;", "Lcom/oplus/aiunit/core/data/SimpleUnitInfo;", "Lkotlin/collections/ArrayList;", "list", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "", "runAvailable", "support", "(Ljava/lang/String;ZZ)V", "toString", "()Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "getDetectName", "b", "Ljava/util/ArrayList;", "unitList", "", "c", "I", "state", "d", "Z", "available", "e", "unavailableBySelf", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class yo5 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String detectName;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public ArrayList<SimpleUnitInfo> unitList;

    /* renamed from: c, reason: from kotlin metadata */
    public int state;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean available;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean unavailableBySelf;

    public yo5(String str) {
        this.detectName = str;
        this.unitList = new ArrayList<>();
    }

    @NotNull
    public String toString() {
        return "DetectInfo(" + this.detectName + Consistents.SPLIT_DOS + this.state + " -> " + this.unitList + Consistents.SPLIT_DOS + this.available + Consistents.SPLIT_DOS + this.unavailableBySelf + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public yo5(@NotNull String detectName, @NotNull ArrayList<SimpleUnitInfo> list) {
        this(detectName);
        Intrinsics.checkNotNullParameter(detectName, "detectName");
        Intrinsics.checkNotNullParameter(list, "list");
        this.unitList = list;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            if (this.unitList.get(i).getAvailableInner()) {
                this.available = true;
                this.unavailableBySelf = this.unitList.get(i).getUnsupportedBySelfInner();
                this.state = this.unitList.get(i).getState();
                break;
            }
            i++;
        }
        if (this.available || this.unitList.isEmpty()) {
            return;
        }
        this.state = this.unitList.get(0).getState();
        this.unavailableBySelf = this.unitList.get(0).getUnsupportedBySelfInner();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public yo5(@NotNull String detectName, boolean z, boolean z2) {
        this(detectName);
        Intrinsics.checkNotNullParameter(detectName, "detectName");
        this.available = z;
        this.state = z ? 1 : 0;
        this.unavailableBySelf = !z2;
    }
}

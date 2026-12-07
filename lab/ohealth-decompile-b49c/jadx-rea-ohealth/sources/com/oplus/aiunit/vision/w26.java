package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.sporthealth.blib.weiget.CardItem;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0017\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/w26;", "Lcom/heytap/sporthealth/blib/weiget/CardItem;", "", "type", DBHealthReviewPlan.TITLE, "subTitle", "color", "<init>", "(IILjava/lang/Integer;Ljava/lang/Integer;)V", CmcdData.STREAMING_FORMAT_HLS, "I", "f", "()I", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public class w26 extends CardItem {
    public static final int i = CardItem.g;

    /* renamed from: h, reason: from kotlin metadata */
    public final int type;

    public /* synthetic */ w26(int i2, int i3, Integer num, Integer num2, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, i3, (i4 & 4) != 0 ? null : num, (i4 & 8) != 0 ? null : num2);
    }

    /* renamed from: f, reason: from getter */
    public final int getType() {
        return this.type;
    }

    public w26(int i2, int i3, @Nullable Integer num, @Nullable Integer num2) {
        super(0, i3, num, true, num2, null);
        this.type = i2;
    }
}

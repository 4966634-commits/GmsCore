package com.heytap.sporthealth.blib.weiget;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0017\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000f\"\u0004\b\u0014\u0010\u0011R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0012\u0010\u0017\"\u0004\b\u001f\u0010\u0019R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b \u0010\u0015\u001a\u0004\b\f\u0010\u0017\"\u0004\b!\u0010\u0019¨\u0006\""}, d2 = {"Lcom/heytap/sporthealth/blib/weiget/CardItem;", "", "", "icon", DBHealthReviewPlan.TITLE, "subTitle", "", XmlReader.VALUE_ENABLE, "color", "assignment", "<init>", "(IILjava/lang/Integer;ZLjava/lang/Integer;Ljava/lang/Integer;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "I", "c", "()I", "setIcon", "(I)V", "b", "e", "setTitle", "Ljava/lang/Integer;", "d", "()Ljava/lang/Integer;", "setSubTitle", "(Ljava/lang/Integer;)V", "Z", "getEnable", "()Z", "setEnable", "(Z)V", "setColor", "f", "setAssignment", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public class CardItem {
    public static final int g = 8;

    /* renamed from: a, reason: from kotlin metadata */
    public int icon;

    /* renamed from: b, reason: from kotlin metadata */
    public int title;

    /* renamed from: c, reason: from kotlin metadata */
    @Nullable
    public Integer subTitle;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean enable;

    /* renamed from: e, reason: from kotlin metadata */
    @Nullable
    public Integer color;

    /* renamed from: f, reason: from kotlin metadata */
    @Nullable
    public Integer assignment;

    public CardItem(int i, int i2, @Nullable Integer num, boolean z, @Nullable Integer num2, @Nullable Integer num3) {
        this.icon = i;
        this.title = i2;
        this.subTitle = num;
        this.enable = z;
        this.color = num2;
        this.assignment = num3;
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public Integer getAssignment() {
        return this.assignment;
    }

    @Nullable
    /* renamed from: b, reason: from getter */
    public final Integer getColor() {
        return this.color;
    }

    /* renamed from: c, reason: from getter */
    public final int getIcon() {
        return this.icon;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public Integer getSubTitle() {
        return this.subTitle;
    }

    /* renamed from: e, reason: from getter */
    public int getTitle() {
        return this.title;
    }
}

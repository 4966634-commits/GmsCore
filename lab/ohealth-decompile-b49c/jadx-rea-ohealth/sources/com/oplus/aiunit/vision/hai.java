package com.oplus.aiunit.vision;

import androidx.compose.ui.unit.Dp;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\u0005\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/hai;", "", "<init>", "()V", "Landroidx/compose/ui/unit/Dp;", "b", UserInfo.SEX_FEMALE, "e", "()F", "width", "c", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "d", "horizontalPadding", "gap", "f", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "cornerRadius", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShareCodeCard.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareCodeCard.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/ShareCodeButtonSpec\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,596:1\n154#2:597\n154#2:598\n154#2:599\n154#2:600\n154#2:601\n*S KotlinDebug\n*F\n+ 1 ShareCodeCard.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/ShareCodeButtonSpec\n*L\n484#1:597\n485#1:598\n486#1:599\n487#1:600\n488#1:601\n*E\n"})
/* loaded from: classes2.dex */
public final class hai {

    @NotNull
    public static final hai a = new hai();

    /* renamed from: b, reason: from kotlin metadata */
    public static final float width = Dp.m4370constructorimpl(92);

    /* renamed from: c, reason: from kotlin metadata */
    public static final float height = Dp.m4370constructorimpl(36);

    /* renamed from: d, reason: from kotlin metadata */
    public static final float horizontalPadding = Dp.m4370constructorimpl(12);

    /* renamed from: e, reason: from kotlin metadata */
    public static final float gap = Dp.m4370constructorimpl(8);

    /* renamed from: f, reason: from kotlin metadata */
    public static final float cornerRadius = Dp.m4370constructorimpl(100);

    public final float a() {
        return cornerRadius;
    }

    public final float b() {
        return gap;
    }

    public final float c() {
        return height;
    }

    public final float d() {
        return horizontalPadding;
    }

    public final float e() {
        return width;
    }
}

package com.heytap.sports.home.compose;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.oplus.aiunit.vision.fw8;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineName;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aC\u0010\n\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000b\"\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\r¨\u0006\u000f"}, d2 = {"Landroid/content/Context;", "context", "", "bgId", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "Lkotlin/Function1;", "Landroid/graphics/Bitmap;", "", "callback", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;IIILkotlin/jvm/functions/Function1;)V", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/CoroutineScope;", "ioScope", "sport_impl_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class SportsHomeCommonKt {

    @NotNull
    public static final CoroutineScope a = CoroutineScopeKt.CoroutineScope(new CoroutineName("SportsHomeCommon").plus(fw8.a.e()));

    public static final void a(@NotNull Context context, int i, int i2, int i3, @NotNull Function1<? super Bitmap, Unit> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (i2 == 0 || i3 == 0) {
            callback.invoke(null);
        } else {
            BuildersKt__Builders_commonKt.launch$default(a, null, null, new SportsHomeCommonKt$getSportsHomeStatBackground$1(i, i2, i3, context, callback, null), 3, null);
        }
    }
}

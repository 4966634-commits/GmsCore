package com.heytap.health.account_impl.manager;

import android.app.Activity;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.account.IAccount;
import com.oplus.aiunit.vision.fo9;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.nm;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00152\u00020\u0001:\u0001\u0017B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JW\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/heytap/health/account_impl/manager/WatchTicketDelegate;", "", "Ljava/lang/Runnable;", "login", "<init>", "(Ljava/lang/Runnable;)V", "Landroid/app/Activity;", "activity", "Lcom/oplus/aiunit/vision/fo9;", "accountClient", "", "appId", "appKey", DBTableConstants.UserBoundDeviceTable.guid, "Lcom/heytap/health/account/IAccount$a;", "Lcom/oplus/aiunit/vision/nm;", "callback", "", "hasInvokeLogin", "autoVerifyIfNeeded", "", "c", "(Landroid/app/Activity;Lcom/oplus/aiunit/vision/fo9;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/heytap/health/account/IAccount$a;ZZ)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/Runnable;", "Lkotlinx/coroutines/CoroutineScope;", "b", "Lkotlinx/coroutines/CoroutineScope;", "scope", "account_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class WatchTicketDelegate {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Runnable login;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final CoroutineScope scope;

    public WatchTicketDelegate(@NotNull Runnable login) {
        Intrinsics.checkNotNullParameter(login, "login");
        this.login = login;
        this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(fw8.a.b("AccountMng")));
    }

    public final void c(@NotNull Activity activity, @NotNull fo9 accountClient, @NotNull String appId, @NotNull String appKey, @NotNull String guid, @NotNull IAccount.a<nm> callback, boolean hasInvokeLogin, boolean autoVerifyIfNeeded) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(accountClient, "accountClient");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appKey, "appKey");
        Intrinsics.checkNotNullParameter(guid, "guid");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(this.scope, null, null, new WatchTicketDelegate$generateTicket$1(accountClient, appKey, guid, activity, callback, appId, autoVerifyIfNeeded, hasInvokeLogin, this, null), 3, null);
    }
}

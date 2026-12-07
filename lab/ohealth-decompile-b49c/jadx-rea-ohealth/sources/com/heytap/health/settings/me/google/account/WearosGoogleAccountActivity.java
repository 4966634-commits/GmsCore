package com.heytap.health.settings.me.google.account;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.Group;
import androidx.health.connect.client.records.Vo2MaxRecord;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.libraries.wear.common.result.Result;
import com.google.android.libraries.wear.common.result.zza;
import com.google.android.libraries.wear.companion.accounts.AccountsTransferResult;
import com.google.android.libraries.wear.companion.accounts.GoogleAccount;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.base.view.exceptionview.DevicePageLayout;
import com.heytap.health.base.view.exceptionview.DevicePageType;
import com.heytap.health.device_settings.impl.R$drawable;
import com.heytap.health.settings.R$id;
import com.heytap.health.settings.R$layout;
import com.heytap.health.settings.R$string;
import com.heytap.health.settings.me.google.account.WearosGoogleAccountActivity;
import com.oplus.aiunit.vision.blo;
import com.oplus.aiunit.vision.gp4;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.oth;
import com.platform.account.webview.constant.Constants;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0002:;B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0010\u0010\u0005J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0005J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0005R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010,\u001a\u00020)8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00104\u001a\u000601R\u00020\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u001e\u00109\u001a\f\u0012\b\u0012\u000606R\u00020\u0000058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108¨\u0006<"}, d2 = {"Lcom/heytap/health/settings/me/google/account/WearosGoogleAccountActivity;", "Lcom/heytap/health/base/base/BaseActivity;", "Landroidx/lifecycle/Observer;", "Lcom/google/android/libraries/wear/companion/accounts/AccountsTransferResult$Result;", "<init>", "()V", "", "va", "Aa", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "value", "ya", "(Lcom/google/android/libraries/wear/companion/accounts/AccountsTransferResult$Result;)V", "onDestroy", "ta", "za", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "TAG", "Lcom/heytap/health/settings/me/google/account/WearosGoogleAccountViewModel;", "j", "Lkotlin/Lazy;", "ua", "()Lcom/heytap/health/settings/me/google/account/WearosGoogleAccountViewModel;", "viewModel", "Landroidx/recyclerview/widget/RecyclerView;", "k", "Landroidx/recyclerview/widget/RecyclerView;", "rvList", "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/base/view/exceptionview/DevicePageLayout;", "dpLayout", "Landroid/view/View;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/view/View;", "viewNoAccount", "Landroid/widget/TextView;", "n", "Landroid/widget/TextView;", "tvTitle", "Landroidx/constraintlayout/widget/Group;", "o", "Landroidx/constraintlayout/widget/Group;", "showDataGroup", "Lcom/heytap/health/settings/me/google/account/WearosGoogleAccountActivity$AccountAdapter;", TtmlNode.TAG_P, "Lcom/heytap/health/settings/me/google/account/WearosGoogleAccountActivity$AccountAdapter;", "accountAdapter", "", "Lcom/heytap/health/settings/me/google/account/WearosGoogleAccountActivity$a;", "q", "Ljava/util/Set;", "dataList", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "AccountAdapter", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWearosGoogleAccountActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WearosGoogleAccountActivity.kt\ncom/heytap/health/settings/me/google/account/WearosGoogleAccountActivity\n+ 2 ViewExt.kt\ncom/heytap/health/base/utils/ViewExtKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,207:1\n47#2,2:208\n47#2,2:210\n1869#3,2:212\n*S KotlinDebug\n*F\n+ 1 WearosGoogleAccountActivity.kt\ncom/heytap/health/settings/me/google/account/WearosGoogleAccountActivity\n*L\n60#1:208,2\n63#1:210,2\n95#1:212,2\n*E\n"})
/* loaded from: classes11.dex */
public final class WearosGoogleAccountActivity extends BaseActivity implements Observer<AccountsTransferResult.Result> {

    /* renamed from: k, reason: from kotlin metadata */
    public RecyclerView rvList;

    /* renamed from: l, reason: from kotlin metadata */
    public DevicePageLayout dpLayout;

    /* renamed from: m, reason: from kotlin metadata */
    public View viewNoAccount;

    /* renamed from: n, reason: from kotlin metadata */
    public TextView tvTitle;

    /* renamed from: o, reason: from kotlin metadata */
    public Group showDataGroup;

    /* renamed from: p, reason: from kotlin metadata */
    public AccountAdapter accountAdapter;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "WearosAccountActivity";

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.m8p
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return WearosGoogleAccountActivity.Ba(this.i);
        }
    });

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Set<a> dataList = new LinkedHashSet();

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u0010\u0012\f\u0012\n0\u0002R\u00060\u0000R\u00020\u00030\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\n\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0011\u001a\u00020\u00102\u000e\u0010\u000e\u001a\n0\u0002R\u00060\u0000R\u00020\u00032\u0006\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014¨\u0006\u0019"}, d2 = {"Lcom/heytap/health/settings/me/google/account/WearosGoogleAccountActivity$AccountAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/heytap/health/settings/me/google/account/WearosGoogleAccountActivity$AccountAdapter$AccountHolder;", "Lcom/heytap/health/settings/me/google/account/WearosGoogleAccountActivity;", "<init>", "(Lcom/heytap/health/settings/me/google/account/WearosGoogleAccountActivity;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "t", "(Landroid/view/ViewGroup;I)Lcom/heytap/health/settings/me/google/account/WearosGoogleAccountActivity$AccountAdapter$AccountHolder;", "getItemCount", "()I", "holder", "position", "", CmcdData.STREAMING_FORMAT_SS, "(Lcom/heytap/health/settings/me/google/account/WearosGoogleAccountActivity$AccountAdapter$AccountHolder;I)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", "dp24", "j", "dp36", "AccountHolder", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nWearosGoogleAccountActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WearosGoogleAccountActivity.kt\ncom/heytap/health/settings/me/google/account/WearosGoogleAccountActivity$AccountAdapter\n+ 2 ViewExt.kt\ncom/heytap/health/base/utils/ViewExtKt\n*L\n1#1,207:1\n47#2,2:208\n*S KotlinDebug\n*F\n+ 1 WearosGoogleAccountActivity.kt\ncom/heytap/health/settings/me/google/account/WearosGoogleAccountActivity$AccountAdapter\n*L\n199#1:208,2\n*E\n"})
    public final class AccountAdapter extends RecyclerView.Adapter<AccountHolder> {

        /* renamed from: i, reason: from kotlin metadata */
        public final int dp24 = oth.a(jf8.a(), 24.0f);

        /* renamed from: j, reason: from kotlin metadata */
        public final int dp36 = oth.a(jf8.a(), 36.0f);

        @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u000b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Lcom/heytap/health/settings/me/google/account/WearosGoogleAccountActivity$AccountAdapter$AccountHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "view", "<init>", "(Lcom/heytap/health/settings/me/google/account/WearosGoogleAccountActivity$AccountAdapter;Landroid/view/View;)V", "Landroid/widget/TextView;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Landroid/widget/TextView;", "H", "()Landroid/widget/TextView;", "tvContent", "Landroid/widget/ImageView;", "j", "Landroid/widget/ImageView;", "G", "()Landroid/widget/ImageView;", "ivImg", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public final class AccountHolder extends RecyclerView.ViewHolder {

            /* renamed from: i, reason: from kotlin metadata */
            @NotNull
            public final TextView tvContent;

            /* renamed from: j, reason: from kotlin metadata */
            @NotNull
            public final ImageView ivImg;
            public final /* synthetic */ AccountAdapter k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AccountHolder(@NotNull AccountAdapter accountAdapter, View view) {
                super(view);
                Intrinsics.checkNotNullParameter(view, "view");
                this.k = accountAdapter;
                View viewFindViewById = view.findViewById(R$id.tv_content);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                this.tvContent = (TextView) viewFindViewById;
                View viewFindViewById2 = view.findViewById(R$id.iv_img);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                this.ivImg = (ImageView) viewFindViewById2;
            }

            @NotNull
            /* renamed from: G, reason: from getter */
            public final ImageView getIvImg() {
                return this.ivImg;
            }

            @NotNull
            /* renamed from: H, reason: from getter */
            public final TextView getTvContent() {
                return this.tvContent;
            }
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nViewExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewExt.kt\ncom/heytap/health/base/utils/ViewExtKt$setAntiShakeClickListener$2\n+ 2 WearosGoogleAccountActivity.kt\ncom/heytap/health/settings/me/google/account/WearosGoogleAccountActivity$AccountAdapter\n*L\n1#1,71:1\n200#2,4:72\n*E\n"})
        public static final class a implements View.OnClickListener {
            public final /* synthetic */ a i;
            public final /* synthetic */ WearosGoogleAccountActivity j;

            public a(a aVar, WearosGoogleAccountActivity wearosGoogleAccountActivity) {
                this.i = aVar;
                this.j = wearosGoogleAccountActivity;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Intrinsics.checkNotNull(view);
                if (this.i.getAccount() == null) {
                    this.j.ta();
                }
            }
        }

        public AccountAdapter() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: getItemCount */
        public int getJ() {
            return WearosGoogleAccountActivity.this.dataList.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: s, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NotNull AccountHolder holder, int position) {
            int i;
            int i2;
            String email;
            Intrinsics.checkNotNullParameter(holder, "holder");
            a aVar = (a) CollectionsKt.toList(WearosGoogleAccountActivity.this.dataList).get(position);
            if (aVar.getAccount() == null) {
                i2 = R$drawable.device_settings_menu_ic_add;
                i = this.dp24;
                email = holder.getTvContent().getContext().getString(R$string.settings_google_account_add);
                Intrinsics.checkNotNullExpressionValue(email, "getString(...)");
            } else {
                i = this.dp36;
                i2 = com.heytap.health.settings.R$drawable.ic_google_avatar;
                email = aVar.getAccount().getEmail();
            }
            holder.getIvImg().setImageResource(i2);
            ViewGroup.LayoutParams layoutParams = holder.getIvImg().getLayoutParams();
            layoutParams.width = i;
            layoutParams.height = i;
            holder.getTvContent().setText(email);
            blo.a(holder.getTvContent(), new a(aVar, WearosGoogleAccountActivity.this));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @NotNull
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public AccountHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewInflate = WearosGoogleAccountActivity.this.getLayoutInflater().inflate(R$layout.item_google_account_list, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            return new AccountHolder(this, viewInflate);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/settings/me/google/account/WearosGoogleAccountActivity$a;", "", "Lcom/google/android/libraries/wear/companion/accounts/GoogleAccount;", Constants.PRODUCT, "<init>", "(Lcom/heytap/health/settings/me/google/account/WearosGoogleAccountActivity;Lcom/google/android/libraries/wear/companion/accounts/GoogleAccount;)V", Vo2MaxRecord.MeasurementMethod.OTHER, "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Lcom/google/android/libraries/wear/companion/accounts/GoogleAccount;", "()Lcom/google/android/libraries/wear/companion/accounts/GoogleAccount;", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @Nullable
        public final GoogleAccount account;

        public a(@Nullable GoogleAccount googleAccount) {
            this.account = googleAccount;
        }

        @Nullable
        /* renamed from: a, reason: from getter */
        public final GoogleAccount getAccount() {
            return this.account;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.areEqual(a.class, other != null ? other.getClass() : null)) {
                return false;
            }
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.heytap.health.settings.me.google.account.WearosGoogleAccountActivity.GoogleAccountWarrper");
            return Intrinsics.areEqual(this.account, ((a) other).account);
        }

        public int hashCode() {
            GoogleAccount googleAccount = this.account;
            if (googleAccount != null) {
                return googleAccount.hashCode();
            }
            return 0;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AccountsTransferResult.Result.values().length];
            try {
                iArr[AccountsTransferResult.Result.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AccountsTransferResult.Result.SOURCE_NO_ACCOUNTS_FOUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AccountsTransferResult.Result.ABORTED_BY_USER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AccountsTransferResult.Result.SKIPPED_BY_USER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewExt.kt\ncom/heytap/health/base/utils/ViewExtKt$setAntiShakeClickListener$2\n+ 2 WearosGoogleAccountActivity.kt\ncom/heytap/health/settings/me/google/account/WearosGoogleAccountActivity\n*L\n1#1,71:1\n61#2,2:72\n*E\n"})
    public static final class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Intrinsics.checkNotNull(view);
            WearosGoogleAccountActivity.this.finish();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewExt.kt\ncom/heytap/health/base/utils/ViewExtKt$setAntiShakeClickListener$2\n+ 2 WearosGoogleAccountActivity.kt\ncom/heytap/health/settings/me/google/account/WearosGoogleAccountActivity\n*L\n1#1,71:1\n64#2,2:72\n*E\n"})
    public static final class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Intrinsics.checkNotNull(view);
            WearosGoogleAccountActivity.this.ta();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e implements Observer, FunctionAdapter {
        public final /* synthetic */ Function1 i;

        public e(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.i = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return this.i;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.i.invoke(obj);
        }
    }

    private final void Aa() {
        Group group = this.showDataGroup;
        View view = null;
        if (group == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showDataGroup");
            group = null;
        }
        group.setVisibility(0);
        View view2 = this.viewNoAccount;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewNoAccount");
        } else {
            view = view2;
        }
        view.setVisibility(8);
    }

    public static final WearosGoogleAccountViewModel Ba(WearosGoogleAccountActivity wearosGoogleAccountActivity) {
        return (WearosGoogleAccountViewModel) new ViewModelProvider(wearosGoogleAccountActivity).get(WearosGoogleAccountViewModel.class);
    }

    private final void va() {
        Aa();
        ua().u().observe(this, new e(new Function1() { // from class: com.oplus.aiunit.vision.n8p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosGoogleAccountActivity.wa(this.i, (DevicePageType) obj);
            }
        }));
        ua().v().observe(this, new e(new Function1() { // from class: com.oplus.aiunit.vision.o8p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return WearosGoogleAccountActivity.xa(this.i, (Result) obj);
            }
        }));
    }

    public static final Unit wa(WearosGoogleAccountActivity wearosGoogleAccountActivity, DevicePageType devicePageType) {
        if (devicePageType == DevicePageType.NORMAL) {
            wearosGoogleAccountActivity.Aa();
        }
        DevicePageLayout devicePageLayout = wearosGoogleAccountActivity.dpLayout;
        if (devicePageLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dpLayout");
            devicePageLayout = null;
        }
        devicePageLayout.setCurrentPageType(devicePageType);
        return Unit.INSTANCE;
    }

    public static final Unit xa(WearosGoogleAccountActivity wearosGoogleAccountActivity, Result result) {
        wearosGoogleAccountActivity.dataList.clear();
        Object zza = result.getZza();
        AccountAdapter accountAdapter = null;
        if (zza instanceof zza) {
            zza = null;
        }
        List list = (List) zza;
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            TextView textView = wearosGoogleAccountActivity.tvTitle;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
                textView = null;
            }
            textView.setVisibility(8);
        } else {
            TextView textView2 = wearosGoogleAccountActivity.tvTitle;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
                textView2 = null;
            }
            textView2.setVisibility(0);
        }
        if (list != null) {
            gp4.d(wearosGoogleAccountActivity.TAG, "googleAccountLiveData result:" + list);
            DevicePageLayout devicePageLayout = wearosGoogleAccountActivity.dpLayout;
            if (devicePageLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dpLayout");
                devicePageLayout = null;
            }
            devicePageLayout.setCurrentPageType(DevicePageType.NORMAL);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                wearosGoogleAccountActivity.dataList.add(wearosGoogleAccountActivity.new a((GoogleAccount) it.next()));
            }
        }
        wearosGoogleAccountActivity.dataList.add(wearosGoogleAccountActivity.new a(null));
        AccountAdapter accountAdapter2 = wearosGoogleAccountActivity.accountAdapter;
        if (accountAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accountAdapter");
        } else {
            accountAdapter = accountAdapter2;
        }
        accountAdapter.notifyDataSetChanged();
        return Unit.INSTANCE;
    }

    @Override // com.heytap.health.base.base.BaseActivity, com.heytap.health.base.base.BaseViewSizeControl
    public /* bridge */ /* synthetic */ void handleContentView(View view) {
        super.handleContentView(view);
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R$layout.settings_layout_google_account);
        COUIToolbar cOUIToolbar = (COUIToolbar) findViewById(R$id.lib_base_toolbar);
        this.mToolbar = cOUIToolbar;
        cOUIToolbar.setTitle(getString(R$string.settings_google));
        initToolbar(this.mToolbar, true);
        View viewFindViewById = findViewById(R$id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.tvTitle = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.group_list);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.showDataGroup = (Group) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.tv_cancel);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        blo.a(viewFindViewById3, new c());
        View viewFindViewById4 = findViewById(R$id.btn_retry);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        blo.a(viewFindViewById4, new d());
        View viewFindViewById5 = findViewById(R$id.view_not_account);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.viewNoAccount = viewFindViewById5;
        View viewFindViewById6 = findViewById(R$id.dpl_layout);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.dpLayout = (DevicePageLayout) viewFindViewById6;
        View viewFindViewById7 = findViewById(R$id.rv_list);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById7;
        this.rvList = recyclerView;
        AccountAdapter accountAdapter = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvList");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.accountAdapter = new AccountAdapter();
        RecyclerView recyclerView2 = this.rvList;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rvList");
            recyclerView2 = null;
        }
        AccountAdapter accountAdapter2 = this.accountAdapter;
        if (accountAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("accountAdapter");
        } else {
            accountAdapter = accountAdapter2;
        }
        recyclerView2.setAdapter(accountAdapter);
        va();
    }

    @Override // com.heytap.health.base.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ua().r();
    }

    public final void ta() {
        ua().y().observe(this, this);
    }

    public final WearosGoogleAccountViewModel ua() {
        return (WearosGoogleAccountViewModel) this.viewModel.getValue();
    }

    @Override // androidx.lifecycle.Observer
    /* renamed from: ya, reason: merged with bridge method [inline-methods] */
    public void onChanged(@NotNull AccountsTransferResult.Result value) {
        Intrinsics.checkNotNullParameter(value, "value");
        gp4.d(this.TAG, "onChanged " + value);
        int i = b.$EnumSwitchMapping$0[value.ordinal()];
        if (i != 1) {
            if (i == 2) {
                za();
            } else {
                if (i == 3 || i == 4) {
                    return;
                }
                iin.d(getString(com.heytap.health.watchpair.R$string.oobe_sync_google_account_fail));
            }
        }
    }

    public final void za() {
        Group group = this.showDataGroup;
        View view = null;
        if (group == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showDataGroup");
            group = null;
        }
        group.setVisibility(8);
        View view2 = this.viewNoAccount;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewNoAccount");
        } else {
            view = view2;
        }
        view.setVisibility(0);
    }
}

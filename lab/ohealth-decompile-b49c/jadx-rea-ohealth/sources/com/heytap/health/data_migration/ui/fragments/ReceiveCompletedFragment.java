package com.heytap.health.data_migration.ui.fragments;

import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.data_migration.R$id;
import com.heytap.health.data_migration.R$layout;
import com.heytap.health.data_migration.R$string;
import com.oplus.aiunit.vision.f2b;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.Nullable;
import org.simpleframework.xml.strategy.Name;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u0000 \u001f2\u00020\u00012\u00020\u0002:\u0001 B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u0019\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u000f\u0010\nJ\u001d\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0012\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001b¨\u0006!"}, d2 = {"Lcom/heytap/health/data_migration/ui/fragments/ReceiveCompletedFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "Landroid/view/View$OnClickListener;", "<init>", "()V", "", "initData", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "", "h0", "()I", "v", "onClick", "", Name.LENGTH, "cost", "n0", "(JJ)V", "bytes", "", "l0", "(J)Ljava/lang/String;", "m0", "n", "J", "mLength", "o", "mCost", TtmlNode.TAG_P, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "data_migration_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nReceiveCompletedFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ReceiveCompletedFragment.kt\ncom/heytap/health/data_migration/ui/fragments/ReceiveCompletedFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,64:1\n1#2:65\n*E\n"})
/* loaded from: classes10.dex */
public final class ReceiveCompletedFragment extends BaseFragment implements View.OnClickListener {

    /* renamed from: n, reason: from kotlin metadata */
    public long mLength = -1;

    /* renamed from: o, reason: from kotlin metadata */
    public long mCost = -1;

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getLayout() {
        return R$layout.fragment_receive_success;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@Nullable View view) {
        String str;
        String string;
        g0(R$id.continue_button).setOnClickListener(this);
        FragmentActivity activity = getActivity();
        if (activity == null || (string = activity.getString(R$string.data_receive_success_tip)) == null) {
            str = null;
        } else {
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            str = String.format(string, Arrays.copyOf(new Object[]{l0(this.mLength), m0(this.mCost)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        ((TextView) g0(R$id.tips)).setText(str);
    }

    public final String l0(long bytes) {
        String str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(bytes / 1048576.0d)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        f2b.c("ReceiveCompletedFragment", "convertBytesToMB format is " + str);
        return str;
    }

    public final String m0(long cost) {
        String str;
        String string;
        String string2;
        String string3;
        long j = cost / 1000;
        f2b.c("ReceiveCompletedFragment", "convertTime cost = " + cost + ", time = " + j);
        String str2 = null;
        if (j < 60) {
            FragmentActivity activity = getActivity();
            if (activity == null || (string3 = activity.getString(R$string.data_second)) == null) {
                return null;
            }
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str3 = String.format(string3, Arrays.copyOf(new Object[]{Long.valueOf(j)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            return str3;
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 == null || (string2 = activity2.getString(R$string.data_minute)) == null) {
            str = null;
        } else {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            str = String.format(string2, Arrays.copyOf(new Object[]{Long.valueOf(j / 60)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        }
        FragmentActivity activity3 = getActivity();
        if (activity3 != null && (string = activity3.getString(R$string.data_second)) != null) {
            StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
            str2 = String.format(string, Arrays.copyOf(new Object[]{Long.valueOf(j % 60)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        }
        return str + " " + str2;
    }

    public final void n0(long length, long cost) {
        f2b.c("ReceiveCompletedFragment", "setFileData() called with: length = " + length + ", cost = " + cost);
        this.mLength = length;
        this.mCost = cost;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View v) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }
}

package com.heytap.health.devicelog;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequest;
import androidx.activity.result.PickVisualMediaRequestKt;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.preference.DialogPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceScreen;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.preference.COUICheckedLinearLayout;
import com.coui.appcompat.preference.COUIInputPreference;
import com.coui.appcompat.preference.COUIListPreference;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.device_settings.impl.R$array;
import com.heytap.health.device_settings.impl.R$id;
import com.heytap.health.device_settings.impl.R$menu;
import com.heytap.health.device_settings.impl.R$string;
import com.heytap.health.devicelog.DeviceFeedBackActivity;
import com.heytap.health.devicelog.DeviceFeedBackFragment;
import com.heytap.health.devicelog.all.DeviceLogsActivity;
import com.heytap.health.devicelog.feedback.Feedback;
import com.heytap.health.devicelog.feedback.FeedbackOption;
import com.heytap.health.devicelog.history.HistoryActivity;
import com.heytap.health.devicemanager.processor.bean.UserDeviceInfo;
import com.heytap.health.ui.R$color;
import com.heytap.sporthealth.blib.adapter.JVBrecvAdapter;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment;
import com.heytap.sporthealth.blib.helper.DialogCOUIPreference;
import com.heytap.sporthealth.blib.helper.HCOUIJumpPreference;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.rne;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.xt7;
import com.platform.account.webview.constant.Constants;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00040\u0003B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0006J\u0013\u0010\u0012\u001a\u00020\u000f*\u00020\u0011H\u0017¢\u0006\u0004\b\u0012\u0010\u0013J\u0019\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0019\u001a\u00020\u000f*\u00020\u0018H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001e\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\"\u001a\u00020\u00078\u0002X\u0082D¢\u0006\u0006\n\u0004\b \u0010!R\u001c\u0010'\u001a\b\u0012\u0004\u0012\u00020$0#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&R\"\u0010+\u001a\u0010\u0012\f\u0012\n )*\u0004\u0018\u00010(0(0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010&¨\u0006,"}, d2 = {"Lcom/heytap/health/devicelog/DeviceFeedBackFragment;", "Lcom/heytap/sporthealth/blib/basic/ui/BasicPreferenceFragment;", "Lcom/heytap/health/devicelog/FeedBackViewModel;", "Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;", "Lcom/heytap/sporthealth/blib/adapter/vb/JViewBean;", "<init>", "()V", "", "s0", "()Ljava/lang/Integer;", "Landroid/view/MenuItem;", "item", "", "onOptionsItemSelected", "(Landroid/view/MenuItem;)Z", "", Constants.JS_ACTION_ON_RESUME, "Landroidx/preference/PreferenceScreen;", "w0", "(Landroidx/preference/PreferenceScreen;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/widget/FrameLayout;", "p0", "(Landroid/widget/FrameLayout;)V", "Landroid/view/View;", "view", "itemData", "n2", "(Landroid/view/View;Lcom/heytap/sporthealth/blib/adapter/vb/JViewBean;)V", "q", "I", "maxImgCounts", "Landroidx/activity/result/ActivityResultLauncher;", "Landroidx/activity/result/PickVisualMediaRequest;", "r", "Landroidx/activity/result/ActivityResultLauncher;", "pickMultipleMedia", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", CmcdData.STREAMING_FORMAT_SS, "startForResult", "device_settings_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDeviceFeedBackFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DeviceFeedBackFragment.kt\ncom/heytap/health/devicelog/DeviceFeedBackFragment\n+ 2 WidgetExt.kt\ncom/heytap/sporthealth/blib/helper/WidgetExtKt\n+ 3 WidgetExt.kt\ncom/heytap/sporthealth/blib/helper/WidgetExtKt$goTo$2\n+ 4 View.kt\nandroidx/core/view/ViewKt\n+ 5 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 6 TextView.kt\nandroidx/core/widget/TextViewKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 SpannableStringBuilder.kt\nandroidx/core/text/SpannableStringBuilderKt\n+ 9 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,318:1\n779#2,2:319\n781#2:322\n779#3:321\n157#4,8:323\n200#5:331\n200#5:332\n200#5:363\n200#5:364\n200#5:367\n200#5:376\n200#5:385\n200#5:394\n200#5:437\n58#6,23:333\n93#6,3:356\n58#6,23:401\n93#6,3:424\n1563#7:359\n1634#7,3:360\n1869#7,2:431\n1563#7:433\n1634#7,3:434\n41#8,2:365\n115#8:368\n74#8,4:369\n43#8:373\n41#8,2:374\n115#8:377\n74#8,4:378\n43#8:382\n41#8,2:383\n115#8:386\n74#8,4:387\n43#8:391\n41#8,2:392\n115#8:395\n74#8,4:396\n43#8:400\n37#9:427\n36#9,3:428\n*S KotlinDebug\n*F\n+ 1 DeviceFeedBackFragment.kt\ncom/heytap/health/devicelog/DeviceFeedBackFragment\n*L\n59#1:319,2\n59#1:322\n59#1:321\n68#1:323,8\n310#1:331\n311#1:332\n121#1:363\n125#1:364\n167#1:367\n152#1:376\n179#1:385\n202#1:394\n301#1:437\n82#1:333,23\n82#1:356,3\n247#1:401,23\n247#1:424,3\n119#1:359\n119#1:360,3\n283#1:431,2\n286#1:433\n286#1:434,3\n166#1:365,2\n167#1:368\n167#1:369,4\n166#1:373\n150#1:374,2\n152#1:377\n152#1:378,4\n150#1:382\n177#1:383,2\n179#1:386\n179#1:387,4\n177#1:391\n200#1:392,2\n202#1:395\n202#1:396,4\n200#1:400\n259#1:427\n259#1:428,3\n*E\n"})
/* loaded from: classes10.dex */
public final class DeviceFeedBackFragment extends BasicPreferenceFragment<FeedBackViewModel> implements OnViewClickListener<JViewBean> {

    /* renamed from: q, reason: from kotlin metadata */
    public final int maxImgCounts = 3;

    /* renamed from: r, reason: from kotlin metadata */
    public ActivityResultLauncher<PickVisualMediaRequest> pickMultipleMedia;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final ActivityResultLauncher<Intent> startForResult;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\r\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0010\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u000e¨\u0006\u0012¸\u0006\u0011"}, d2 = {"androidx/core/widget/TextViewKt$addTextChangedListener$textWatcher$1", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", CmcdData.STREAMING_FORMAT_SS, "", "afterTextChanged", "(Landroid/text/Editable;)V", "", "text", "", TtmlNode.START, DataCollection.COUNT, TtmlNode.ANNOTATION_POSITION_AFTER, "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", TtmlNode.ANNOTATION_POSITION_BEFORE, "onTextChanged", "androidx/core/widget/TextViewKt$doAfterTextChanged$$inlined$addTextChangedListener$default$1", "core-ktx_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$textWatcher$1\n+ 2 DeviceFeedBackFragment.kt\ncom/heytap/health/devicelog/DeviceFeedBackFragment\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$1\n+ 4 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$2\n*L\n1#1,97:1\n83#2,2:98\n71#3:100\n77#4:101\n*E\n"})
    public static final class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable s) {
            String string;
            FeedBackViewModel feedBackViewModelQ0 = DeviceFeedBackFragment.this.q0();
            if (s == null || (string = s.toString()) == null) {
                string = "";
            }
            feedBackViewModelQ0.w0(string);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence text, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence text, int start, int before, int count) {
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\r\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0010\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u000e¨\u0006\u0012¸\u0006\u0011"}, d2 = {"androidx/core/widget/TextViewKt$addTextChangedListener$textWatcher$1", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", CmcdData.STREAMING_FORMAT_SS, "", "afterTextChanged", "(Landroid/text/Editable;)V", "", "text", "", TtmlNode.START, DataCollection.COUNT, TtmlNode.ANNOTATION_POSITION_AFTER, "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", TtmlNode.ANNOTATION_POSITION_BEFORE, "onTextChanged", "androidx/core/widget/TextViewKt$doAfterTextChanged$$inlined$addTextChangedListener$default$1", "core-ktx_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$textWatcher$1\n+ 2 DeviceFeedBackFragment.kt\ncom/heytap/health/devicelog/DeviceFeedBackFragment\n+ 3 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$1\n+ 4 TextView.kt\nandroidx/core/widget/TextViewKt$addTextChangedListener$2\n*L\n1#1,97:1\n248#2,2:98\n71#3:100\n77#4:101\n*E\n"})
    public static final class b implements TextWatcher {
        public b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable s) {
            String string;
            FeedBackViewModel feedBackViewModelQ0 = DeviceFeedBackFragment.this.q0();
            if (s == null || (string = s.toString()) == null) {
                string = "";
            }
            feedBackViewModelQ0.B0(string);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence text, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence text, int start, int before, int count) {
        }
    }

    public DeviceFeedBackFragment() {
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.kt5
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                DeviceFeedBackFragment.F3(this.a, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.startForResult = activityResultLauncherRegisterForActivityResult;
    }

    public static final Unit A3(final DeviceFeedBackFragment deviceFeedBackFragment, HCOUIJumpPreference jump) {
        Intrinsics.checkNotNullParameter(jump, "$this$jump");
        jump.setVisible(!deviceFeedBackFragment.q0().getSuggestion());
        jump.setTitle(deviceFeedBackFragment.getString(R$string.device_settings_log_more));
        deviceFeedBackFragment.m7(jump, new Function1() { // from class: com.oplus.aiunit.vision.ut5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackFragment.B3(this.i, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final void B2(DeviceFeedBackFragment deviceFeedBackFragment, COUIRecyclerView cOUIRecyclerView, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        List list = it;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(new rne((String) it2.next()));
        }
        if (arrayList.size() >= deviceFeedBackFragment.maxImgCounts) {
            RecyclerView.Adapter adapter = cOUIRecyclerView.getAdapter();
            JVBrecvAdapter jVBrecvAdapter = (JVBrecvAdapter) (adapter instanceof JVBrecvAdapter ? adapter : null);
            if (jVBrecvAdapter != null) {
                jVBrecvAdapter.refreshAllData(arrayList);
                return;
            }
            return;
        }
        RecyclerView.Adapter adapter2 = cOUIRecyclerView.getAdapter();
        if (!(adapter2 instanceof JVBrecvAdapter)) {
            adapter2 = null;
        }
        JVBrecvAdapter jVBrecvAdapter2 = (JVBrecvAdapter) adapter2;
        if (jVBrecvAdapter2 != null) {
            List mutableList = CollectionsKt.toMutableList((Collection) arrayList);
            mutableList.add(new rne(null, 1, null));
            jVBrecvAdapter2.refreshAllData(CollectionsKt.toList(mutableList));
        }
    }

    public static final Unit B3(DeviceFeedBackFragment deviceFeedBackFragment, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ActivityResultLauncher<Intent> activityResultLauncher = deviceFeedBackFragment.startForResult;
        Intent intent = new Intent(deviceFeedBackFragment.requireActivity(), (Class<?>) DeviceLogsActivity.class);
        String strA = DeviceLogsActivity.INSTANCE.a();
        FeedbackOption value = deviceFeedBackFragment.q0().s0().getValue();
        Intrinsics.checkNotNull(value);
        intent.putExtra(strA, (String[]) value.getLogNames().toArray(new String[0]));
        activityResultLauncher.launch(intent);
        return Unit.INSTANCE;
    }

    public static final Unit C3(final DeviceFeedBackFragment deviceFeedBackFragment, HCOUIJumpPreference jump) {
        Intrinsics.checkNotNullParameter(jump, "$this$jump");
        jump.setVisible(!deviceFeedBackFragment.q0().getSuggestion());
        jump.setTitle(R$string.device_settings_title_suggestion);
        jump.setSummary(R$string.device_settings_title_suggestion_desc);
        deviceFeedBackFragment.m7(jump, new Function1() { // from class: com.oplus.aiunit.vision.wt5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackFragment.E3(this.i, (Preference) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit E2(DeviceFeedBackFragment deviceFeedBackFragment, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        ViewDsl.x7(deviceFeedBackFragment, textView, 0, w0h.b(8.0f), 0, 0, 13, null);
        textView.setText(w0h.j(R$string.device_settings_feedback_img_desc));
        textView.setAlpha(0.26f);
        textView.setTextSize(12.0f);
        textView.setTextColor(w0h.e(R$color.lib_ui_black));
        return Unit.INSTANCE;
    }

    public static final Unit E3(DeviceFeedBackFragment deviceFeedBackFragment, Preference it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FragmentActivity fragmentActivityRequireActivity = deviceFeedBackFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        DeviceFeedBackActivity.Companion.b(DeviceFeedBackActivity.INSTANCE, fragmentActivityRequireActivity, true, null, 4, null);
        fragmentActivityRequireActivity.finish();
        return Unit.INSTANCE;
    }

    public static final void F3(DeviceFeedBackFragment deviceFeedBackFragment, ActivityResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        FeedBackViewModel feedBackViewModelQ0 = deviceFeedBackFragment.q0();
        Intent data = it.getData();
        Intrinsics.checkNotNull(data);
        String[] stringArrayExtra = data.getStringArrayExtra(DeviceLogsActivity.INSTANCE.a());
        Intrinsics.checkNotNull(stringArrayExtra);
        feedBackViewModelQ0.D0(ArraysKt.toList(stringArrayExtra));
    }

    public static final Unit G2(FrameLayout.LayoutParams frameLayoutParam) {
        Intrinsics.checkNotNullParameter(frameLayoutParam, "$this$frameLayoutParam");
        frameLayoutParam.gravity = 81;
        return Unit.INSTANCE;
    }

    public static final Unit H2(DeviceFeedBackFragment deviceFeedBackFragment, final EditText editTextView) {
        Intrinsics.checkNotNullParameter(editTextView, "$this$editTextView");
        editTextView.setMaxLines(6);
        editTextView.setBackground(null);
        editTextView.setFilters(new InputFilter.LengthFilter[]{new InputFilter.LengthFilter(300)});
        editTextView.setGravity(8388659);
        editTextView.addTextChangedListener(deviceFeedBackFragment.new a());
        deviceFeedBackFragment.r0(deviceFeedBackFragment.mapChangeNoNull(deviceFeedBackFragment.q0().s0(), new Function1() { // from class: com.oplus.aiunit.vision.lu5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackFragment.J2((FeedbackOption) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.mu5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeviceFeedBackFragment.K2(editTextView, (String) obj);
            }
        });
        if (deviceFeedBackFragment.q0().getSuggestion()) {
            editTextView.setHint(w0h.j(R$string.device_settings_title_suggestion_desc));
        } else {
            editTextView.setHint(w0h.j(R$string.device_settings_feedback_defalut));
        }
        editTextView.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.oplus.aiunit.vision.nu5
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return DeviceFeedBackFragment.L2(textView, i, keyEvent);
            }
        });
        return Unit.INSTANCE;
    }

    public static final String J2(FeedbackOption it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getBugDetail();
    }

    public static final void K2(EditText editText, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(editText.getText().toString(), it)) {
            return;
        }
        editText.setText(it);
    }

    public static final boolean L2(TextView textView, int i, KeyEvent keyEvent) {
        return true;
    }

    public static final Unit M2(DeviceFeedBackFragment deviceFeedBackFragment, final TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        ViewDsl.x7(deviceFeedBackFragment, textView, 0, w0h.b(8.0f), 0, 0, 13, null);
        deviceFeedBackFragment.r0(deviceFeedBackFragment.mapChangeNoNull(deviceFeedBackFragment.q0().s0(), new Function1() { // from class: com.oplus.aiunit.vision.ou5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackFragment.N2((FeedbackOption) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.pu5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeviceFeedBackFragment.O2(textView, (String) obj);
            }
        });
        ViewDsl.M4(deviceFeedBackFragment, textView, null, 1, null);
        ViewDsl.w5(deviceFeedBackFragment, textView, -2, 0, new Function1() { // from class: com.oplus.aiunit.vision.qu5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackFragment.P2((FrameLayout.LayoutParams) obj);
            }
        }, 2, null);
        return Unit.INSTANCE;
    }

    public static final String N2(FeedbackOption it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getBugDetail();
    }

    public static final void O2(TextView textView, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        textView.setText(it.length() + "/300");
    }

    public static final Unit P2(FrameLayout.LayoutParams frameLayoutParam) {
        Intrinsics.checkNotNullParameter(frameLayoutParam, "$this$frameLayoutParam");
        frameLayoutParam.gravity = 85;
        frameLayoutParam.bottomMargin = w0h.b(74.0f);
        return Unit.INSTANCE;
    }

    public static final Unit S2(final DeviceFeedBackFragment deviceFeedBackFragment, HCOUIPreferenceCategory category) throws Resources.NotFoundException {
        String name;
        Intrinsics.checkNotNullParameter(category, "$this$category");
        category.setVisible(!deviceFeedBackFragment.q0().getSuggestion());
        PrefDsl.b6(deviceFeedBackFragment, category, null, null, false, new Function1() { // from class: com.oplus.aiunit.vision.bv5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackFragment.T2(this.i, (DialogCOUIPreference) obj);
            }
        }, 7, null);
        final String[] strArrP = w0h.p(R$array.device_settings_log_reproduce_rate);
        PrefDsl.d6(deviceFeedBackFragment, category, "reproduceRate", false, new Function1() { // from class: com.oplus.aiunit.vision.cv5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackFragment.b3(this.i, strArrP, (COUIListPreference) obj);
            }
        }, 2, null);
        if (deviceFeedBackFragment.q0().q0().getIsRTOSDevice()) {
            PrefDsl.y5(deviceFeedBackFragment, category, null, false, new Function1() { // from class: com.oplus.aiunit.vision.lt5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DeviceFeedBackFragment.h3(this.i, (DialogCOUIPreference) obj);
                }
            }, 3, null);
        } else {
            FeedBackViewModel feedBackViewModelQ0 = deviceFeedBackFragment.q0();
            UserDeviceInfo userDeviceInfoH = lo4.managerApi.h();
            if (userDeviceInfoH == null || (name = userDeviceInfoH.getName()) == null) {
                name = "智能表";
            }
            feedBackViewModelQ0.H0(name);
        }
        return Unit.INSTANCE;
    }

    public static final Unit T2(final DeviceFeedBackFragment deviceFeedBackFragment, final DialogCOUIPreference timePicker) {
        Intrinsics.checkNotNullParameter(timePicker, "$this$timePicker");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i = R$string.device_settings_procuct_time;
        spannableStringBuilder.append((CharSequence) deviceFeedBackFragment.getString(i));
        FragmentActivity fragmentActivityRequireActivity = deviceFeedBackFragment.requireActivity();
        if (!(fragmentActivityRequireActivity instanceof BaseActivity)) {
            fragmentActivityRequireActivity = null;
        }
        BaseActivity baseActivity = (BaseActivity) fragmentActivityRequireActivity;
        Intrinsics.checkNotNull(baseActivity);
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(deviceFeedBackFragment.errorColor(baseActivity));
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "*");
        spannableStringBuilder.setSpan(foregroundColorSpan, length, spannableStringBuilder.length(), 17);
        timePicker.setTitle(new SpannedString(spannableStringBuilder));
        timePicker.setSummary(deviceFeedBackFragment.getString(R$string.device_settings_procuct_time_desc));
        String string = deviceFeedBackFragment.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        timePicker.setDialogTitle(StringsKt.trim((CharSequence) string).toString());
        deviceFeedBackFragment.s4(timePicker, new Function1() { // from class: com.oplus.aiunit.vision.xt5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackFragment.U2(this.i, obj);
            }
        });
        deviceFeedBackFragment.r0(deviceFeedBackFragment.mapChangeNoNull(deviceFeedBackFragment.q0().s0(), new Function1() { // from class: com.oplus.aiunit.vision.yt5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackFragment.Y2((FeedbackOption) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.zt5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeviceFeedBackFragment.a3(timePicker, deviceFeedBackFragment, ((Long) obj).longValue());
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit U2(DeviceFeedBackFragment deviceFeedBackFragment, Object it) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(it, "it");
        deviceFeedBackFragment.q0().J0(Long.parseLong(it.toString()));
        return Unit.INSTANCE;
    }

    public static final Long Y2(FeedbackOption it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getRecentTime();
    }

    public static final Boolean Z1(DeviceFeedBackFragment deviceFeedBackFragment, FeedbackOption it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!TextUtils.isEmpty(it.getBugDetail()) && (deviceFeedBackFragment.q0().getSuggestion() || !(it.getRecentTime() == null || it.getReproduceRate() == null || it.getLogType() == null)));
    }

    public static final void a3(DialogCOUIPreference dialogCOUIPreference, DeviceFeedBackFragment deviceFeedBackFragment, long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        FragmentActivity fragmentActivityRequireActivity = deviceFeedBackFragment.requireActivity();
        if (!(fragmentActivityRequireActivity instanceof BaseActivity)) {
            fragmentActivityRequireActivity = null;
        }
        BaseActivity baseActivity = (BaseActivity) fragmentActivityRequireActivity;
        Intrinsics.checkNotNull(baseActivity);
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(deviceFeedBackFragment.themeColor(baseActivity));
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) new SimpleDateFormat("yyyy/MM/dd HH:mm").format(Long.valueOf(j)));
        spannableStringBuilder.setSpan(foregroundColorSpan, length, spannableStringBuilder.length(), 17);
        dialogCOUIPreference.l(new SpannedString(spannableStringBuilder));
    }

    public static final Unit b3(final DeviceFeedBackFragment deviceFeedBackFragment, final String[] strArr, final COUIListPreference singleSelect) {
        Intrinsics.checkNotNullParameter(singleSelect, "$this$singleSelect");
        singleSelect.setPersistent(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i = R$string.device_settings_product_rate;
        spannableStringBuilder.append((CharSequence) deviceFeedBackFragment.getString(i));
        FragmentActivity fragmentActivityRequireActivity = deviceFeedBackFragment.requireActivity();
        if (!(fragmentActivityRequireActivity instanceof BaseActivity)) {
            fragmentActivityRequireActivity = null;
        }
        BaseActivity baseActivity = (BaseActivity) fragmentActivityRequireActivity;
        Intrinsics.checkNotNull(baseActivity);
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(deviceFeedBackFragment.errorColor(baseActivity));
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "*");
        spannableStringBuilder.setSpan(foregroundColorSpan, length, spannableStringBuilder.length(), 17);
        singleSelect.setTitle(new SpannedString(spannableStringBuilder));
        String string = deviceFeedBackFragment.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        singleSelect.setDialogTitle(StringsKt.trim((CharSequence) string).toString());
        String[] strArr2 = strArr;
        singleSelect.setEntryValues(strArr2);
        singleSelect.setEntries(strArr2);
        deviceFeedBackFragment.s4(singleSelect, new Function1() { // from class: com.oplus.aiunit.vision.cu5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackFragment.c3(this.i, strArr, obj);
            }
        });
        deviceFeedBackFragment.r0(deviceFeedBackFragment.mapChangeNoNull(deviceFeedBackFragment.q0().s0(), new Function1() { // from class: com.oplus.aiunit.vision.du5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackFragment.d3((FeedbackOption) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.eu5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeviceFeedBackFragment.g3(singleSelect, strArr, ((Integer) obj).intValue());
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit c3(DeviceFeedBackFragment deviceFeedBackFragment, String[] strArr, Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        deviceFeedBackFragment.q0().L0(ArraysKt.indexOf(strArr, it.toString()));
        return Unit.INSTANCE;
    }

    public static final Integer d3(FeedbackOption it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getReproduceRate();
    }

    public static final void g3(COUIListPreference cOUIListPreference, String[] strArr, int i) {
        cOUIListPreference.o(strArr[i]);
    }

    public static final Unit h2(DeviceFeedBackFragment deviceFeedBackFragment) {
        if (deviceFeedBackFragment.q0().getSuggestion() || lo4.managerApi.isCurrentConnected()) {
            FragmentActivity fragmentActivityRequireActivity = deviceFeedBackFragment.requireActivity();
            if (!(fragmentActivityRequireActivity instanceof BaseActivity)) {
                fragmentActivityRequireActivity = null;
            }
            BaseActivity baseActivity = (BaseActivity) fragmentActivityRequireActivity;
            Intrinsics.checkNotNull(baseActivity);
            baseActivity.showDialogLoading();
            deviceFeedBackFragment.q0().v0();
        } else {
            xt7.l(com.heytap.health.base.R$string.lib_base_disconnect_error_tips);
        }
        return Unit.INSTANCE;
    }

    public static final Unit h3(final DeviceFeedBackFragment deviceFeedBackFragment, final DialogCOUIPreference dialog) {
        Intrinsics.checkNotNullParameter(dialog, "$this$dialog");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i = R$string.device_settings_log_type_sence;
        spannableStringBuilder.append((CharSequence) deviceFeedBackFragment.getString(i));
        FragmentActivity fragmentActivityRequireActivity = deviceFeedBackFragment.requireActivity();
        if (!(fragmentActivityRequireActivity instanceof BaseActivity)) {
            fragmentActivityRequireActivity = null;
        }
        BaseActivity baseActivity = (BaseActivity) fragmentActivityRequireActivity;
        Intrinsics.checkNotNull(baseActivity);
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(deviceFeedBackFragment.errorColor(baseActivity));
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) "*");
        spannableStringBuilder.setSpan(foregroundColorSpan, length, spannableStringBuilder.length(), 17);
        dialog.setTitle(new SpannedString(spannableStringBuilder));
        String string = deviceFeedBackFragment.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        dialog.setDialogTitle(StringsKt.trim((CharSequence) string).toString());
        dialog.K(new Function2() { // from class: com.oplus.aiunit.vision.qt5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DeviceFeedBackFragment.j3(this.i, (DialogPreference) obj, (COUIAlertDialogBuilder) obj2);
            }
        });
        deviceFeedBackFragment.r0(deviceFeedBackFragment.mapChangeNoNull(deviceFeedBackFragment.q0().s0(), new Function1() { // from class: com.oplus.aiunit.vision.rt5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackFragment.n3((FeedbackOption) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.st5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeviceFeedBackFragment.q3(dialog, (String) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit j3(final DeviceFeedBackFragment deviceFeedBackFragment, DialogPreference dialogPreference, COUIAlertDialogBuilder it) {
        String logType;
        Intrinsics.checkNotNullParameter(dialogPreference, "<this>");
        Intrinsics.checkNotNullParameter(it, "it");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        Context context = dialogPreference.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ProblemPicker problemPicker = new ProblemPicker(context);
        FeedbackOption value = deviceFeedBackFragment.q0().s0().getValue();
        if (value != null && (logType = value.getLogType()) != null) {
            List listSplit$default = StringsKt.split$default((CharSequence) logType, new String[]{"/"}, false, 0, 6, (Object) null);
            problemPicker.m((String) listSplit$default.get(0), (String) listSplit$default.get(1));
        }
        problemPicker.setListener(new Function2() { // from class: com.oplus.aiunit.vision.ju5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return DeviceFeedBackFragment.l3(objectRef, (String) obj, (String) obj2);
            }
        });
        it.setView(problemPicker);
        it.setPositiveButton(dialogPreference.getPositiveButtonText(), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ku5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                DeviceFeedBackFragment.m3(this.i, objectRef, dialogInterface, i);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.String] */
    public static final Unit l3(Ref.ObjectRef objectRef, String type, String model) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(model, "model");
        objectRef.element = type + "/" + model;
        return Unit.INSTANCE;
    }

    public static final void m2(DeviceFeedBackFragment deviceFeedBackFragment, List uris) {
        Intrinsics.checkNotNullParameter(uris, "uris");
        if (uris.isEmpty()) {
            f2b.c(Feedback.INSTANCE.a(), "No media selected");
            return;
        }
        f2b.c(Feedback.INSTANCE.a(), "Number of items selected: " + uris);
        List list = uris;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            jf8.a().getContentResolver().takePersistableUriPermission((Uri) it.next(), 1);
        }
        FeedBackViewModel feedBackViewModelQ0 = deviceFeedBackFragment.q0();
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String string = ((Uri) it2.next()).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            arrayList.add(string);
        }
        feedBackViewModelQ0.F0(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void m3(DeviceFeedBackFragment deviceFeedBackFragment, Ref.ObjectRef objectRef, DialogInterface dialogInterface, int i) {
        deviceFeedBackFragment.q0().H0((String) objectRef.element);
    }

    public static final String n3(FeedbackOption it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getLogType();
    }

    public static final Unit p2(final DeviceFeedBackFragment deviceFeedBackFragment, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.N6(deviceFeedBackFragment, category, 0, false, new Function1() { // from class: com.oplus.aiunit.vision.mt5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackFragment.s2(this.i, (ViewGroup) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final void q3(DialogCOUIPreference dialogCOUIPreference, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        dialogCOUIPreference.l(it);
    }

    public static final Unit s2(final DeviceFeedBackFragment deviceFeedBackFragment, ViewGroup layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        deviceFeedBackFragment.box(layout, -1, w0h.b(210.0f), new Function1() { // from class: com.oplus.aiunit.vision.tt5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackFragment.t2(this.i, (FrameLayout) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit s3(final DeviceFeedBackFragment deviceFeedBackFragment, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.A4(deviceFeedBackFragment, category, false, new Function1() { // from class: com.oplus.aiunit.vision.nt5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackFragment.t3(this.i, (COUIInputPreference) obj);
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    public static final Unit t2(final DeviceFeedBackFragment deviceFeedBackFragment, FrameLayout box) {
        Intrinsics.checkNotNullParameter(box, "$this$box");
        deviceFeedBackFragment.editTextView(box, new Function1() { // from class: com.oplus.aiunit.vision.fu5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackFragment.H2(this.i, (EditText) obj);
            }
        });
        deviceFeedBackFragment.textView(box, new Function1() { // from class: com.oplus.aiunit.vision.hu5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackFragment.M2(this.i, (TextView) obj);
            }
        });
        ViewDsl.E0(deviceFeedBackFragment, box, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.iu5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackFragment.w2(this.i, (COUICheckedLinearLayout) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit t3(DeviceFeedBackFragment deviceFeedBackFragment, final COUIInputPreference input) {
        Intrinsics.checkNotNullParameter(input, "$this$input");
        deviceFeedBackFragment.r0(deviceFeedBackFragment.mapChangeNoNull(deviceFeedBackFragment.q0().s0(), new Function1() { // from class: com.oplus.aiunit.vision.au5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackFragment.u3((FeedbackOption) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.bu5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeviceFeedBackFragment.v3(input, (String) obj);
            }
        });
        input.setSingleLineTitle(true);
        input.p().setTitle(deviceFeedBackFragment.getString(R$string.device_settings_feedback_contact));
        input.r(deviceFeedBackFragment.getString(R$string.device_settings_feedback_contact_hint));
        input.p().setMaxCount(12);
        COUIEditText editText = input.p().getEditText();
        Intrinsics.checkNotNullExpressionValue(editText, "getEditText(...)");
        editText.addTextChangedListener(deviceFeedBackFragment.new b());
        return Unit.INSTANCE;
    }

    public static final String u3(FeedbackOption it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getContact();
    }

    public static final void v3(COUIInputPreference cOUIInputPreference, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Editable text = cOUIInputPreference.p().getEditText().getText();
        if (Intrinsics.areEqual(it, text != null ? text.toString() : null)) {
            return;
        }
        cOUIInputPreference.p().getEditText().setText(it);
    }

    public static final Unit w2(final DeviceFeedBackFragment deviceFeedBackFragment, COUICheckedLinearLayout column) {
        Intrinsics.checkNotNullParameter(column, "$this$column");
        deviceFeedBackFragment.recycleView(column, CollectionsKt.mutableListOf(new rne(null, 1, null)), deviceFeedBackFragment, new Function1() { // from class: com.oplus.aiunit.vision.su5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackFragment.x2(this.i, (COUIRecyclerView) obj);
            }
        });
        deviceFeedBackFragment.textView(column, new Function1() { // from class: com.oplus.aiunit.vision.tu5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackFragment.E2(this.i, (TextView) obj);
            }
        });
        deviceFeedBackFragment.frameLayoutParam(column, -1, -2, new Function1() { // from class: com.oplus.aiunit.vision.uu5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackFragment.G2((FrameLayout.LayoutParams) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit w3(final DeviceFeedBackFragment deviceFeedBackFragment, HCOUIPreferenceCategory category) {
        Intrinsics.checkNotNullParameter(category, "$this$category");
        PrefDsl.F5(deviceFeedBackFragment, category, false, new Function1() { // from class: com.oplus.aiunit.vision.ot5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackFragment.A3(this.i, (HCOUIJumpPreference) obj);
            }
        }, 1, null);
        PrefDsl.F5(deviceFeedBackFragment, category, false, new Function1() { // from class: com.oplus.aiunit.vision.pt5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackFragment.C3(this.i, (HCOUIJumpPreference) obj);
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    public static final Unit x2(final DeviceFeedBackFragment deviceFeedBackFragment, final COUIRecyclerView recycleView) {
        Intrinsics.checkNotNullParameter(recycleView, "$this$recycleView");
        deviceFeedBackFragment.r0(deviceFeedBackFragment.mapChangeNoNull(deviceFeedBackFragment.q0().s0(), new Function1() { // from class: com.oplus.aiunit.vision.vu5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackFragment.z2((FeedbackOption) obj);
            }
        }), new Observer() { // from class: com.oplus.aiunit.vision.wu5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                DeviceFeedBackFragment.B2(this.i, recycleView, (List) obj);
            }
        });
        ViewDsl.I1(deviceFeedBackFragment, recycleView, -1, w0h.b(58.0f), null, 4, null);
        return Unit.INSTANCE;
    }

    public static final List z2(FeedbackOption it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getMedias();
    }

    @Override // com.heytap.sporthealth.blib.adapter.face.OnViewClickListener
    /* renamed from: n2, reason: merged with bridge method [inline-methods] */
    public void onItemClicked(@Nullable View view, @NotNull JViewBean itemData) {
        String path;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        boolean z = itemData instanceof rne;
        ActivityResultLauncher<PickVisualMediaRequest> activityResultLauncher = null;
        rne rneVar = (rne) (!z ? null : itemData);
        if ((rneVar != null ? rneVar.getPath() : null) == null) {
            ActivityResultLauncher<PickVisualMediaRequest> activityResultLauncher2 = this.pickMultipleMedia;
            if (activityResultLauncher2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pickMultipleMedia");
            } else {
                activityResultLauncher = activityResultLauncher2;
            }
            activityResultLauncher.launch(PickVisualMediaRequestKt.PickVisualMediaRequest$default(ActivityResultContracts.PickVisualMedia.ImageAndVideo.INSTANCE, 0, false, null, 14, null));
            return;
        }
        FeedBackViewModel feedBackViewModelQ0 = q0();
        if (!z) {
            itemData = null;
        }
        rne rneVar2 = (rne) itemData;
        if (rneVar2 == null || (path = rneVar2.getPath()) == null) {
            path = "";
        }
        feedBackViewModelQ0.t0(path);
    }

    @Override // androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        q0().y0(!q0().getSuggestion());
        ActivityResultLauncher<PickVisualMediaRequest> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.PickMultipleVisualMedia(this.maxImgCounts), new ActivityResultCallback() { // from class: com.oplus.aiunit.vision.vt5
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                DeviceFeedBackFragment.m2(this.a, (List) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.pickMultipleMedia = activityResultLauncherRegisterForActivityResult;
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() != R$id.menu_history) {
            return super.onOptionsItemSelected(item);
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intent intent = new Intent(requireActivity(), (Class<?>) HistoryActivity.class);
        Unit unit = Unit.INSTANCE;
        fragmentActivityRequireActivity.startActivity(intent);
        return true;
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (getListView() != null) {
            RecyclerView listView = getListView();
            Intrinsics.checkNotNullExpressionValue(listView, "getListView(...)");
            listView.setPadding(listView.getPaddingLeft(), listView.getPaddingTop(), listView.getPaddingRight(), w0h.b(100.0f));
        }
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment
    @SuppressLint({"AutoDispose", "CheckResult"})
    public void p0(@NotNull FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<this>");
        ViewDsl.j2(this, frameLayout, new MutableLiveData(w0h.j(R$string.device_settings_feedback_submit)), mapChangeNoNull(q0().s0(), new Function1() { // from class: com.oplus.aiunit.vision.zu5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackFragment.Z1(this.i, (FeedbackOption) obj);
            }
        }), null, new Function0() { // from class: com.oplus.aiunit.vision.av5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return DeviceFeedBackFragment.h2(this.i);
            }
        }, 4, null);
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment
    @Nullable
    public Integer s0() {
        if (q0().getSuggestion()) {
            return null;
        }
        return Integer.valueOf(R$menu.setting_device_feedback_menu);
    }

    @Override // com.heytap.sporthealth.blib.basic.ui.BasicPreferenceFragment
    @SuppressLint({"SimpleDateFormat"})
    public void w0(@NotNull PreferenceScreen preferenceScreen) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.gu5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackFragment.p2(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.ru5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackFragment.S2(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.xu5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackFragment.s3(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
        PrefDsl.c5(this, preferenceScreen, false, new Function1() { // from class: com.oplus.aiunit.vision.yu5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return DeviceFeedBackFragment.w3(this.i, (HCOUIPreferenceCategory) obj);
            }
        }, 1, null);
    }
}

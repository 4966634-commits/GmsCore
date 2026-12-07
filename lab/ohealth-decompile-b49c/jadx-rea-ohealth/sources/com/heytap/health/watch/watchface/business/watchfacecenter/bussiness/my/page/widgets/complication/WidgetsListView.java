package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.complication;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationProvider;
import com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationProviderApp;
import com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationSlot;
import com.google.android.libraries.wear.companion.watchfaces.editor.complications.ComplicationType;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.WidgetsEditActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.complication.ProviderApp;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.complication.WidgetsListAdapter;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.complication.WidgetsListView;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.in1;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.lo4;
import com.oplus.aiunit.vision.ol3;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.tkp;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 I2\u00020\u00012\u00020\u0002:\u0001JB'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b \u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010*\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010-\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00106\u001a\u0002018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00103R\u001b\u0010;\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001b\u0010>\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u00108\u001a\u0004\b=\u0010:R\u001b\u0010A\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u00108\u001a\u0004\b@\u0010:R7\u0010H\u001a\u001e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020C0Bj\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020C`D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u00108\u001a\u0004\bF\u0010G¨\u0006K"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListView;", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListAdapter$b;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor;", "editor", "", "setEditor", "(Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor;)V", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/WidgetsEditActivity;", "activity", "setActivity", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/WidgetsEditActivity;)V", "", "name", "setName", "(Ljava/lang/String;)V", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/complications/ComplicationSlot;", "complicationSlot", "setupData", "(Lcom/google/android/libraries/wear/companion/watchfaces/editor/complications/ComplicationSlot;)V", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/b;", "data", "e", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/b;)V", "b", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListAdapter;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListAdapter;", "mAdapter", "j", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/complications/ComplicationSlot;", "mComplicationSlot", "k", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor;", "mEditor", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/WidgetsEditActivity;", "mActivity", CmcdData.OBJECT_TYPE_MANIFEST, "Ljava/lang/String;", "mName", "", "n", "Z", "mThirdExpand", "o", "mEditing", TtmlNode.TAG_P, "Lkotlin/Lazy;", "getMEmptyBean", "()Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/b;", "mEmptyBean", "q", "getMSelfGroupBean", "mSelfGroupBean", "r", "getMThirdGroupBean", "mThirdGroupBean", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", CmcdData.STREAMING_FORMAT_SS, "getMMap", "()Ljava/util/HashMap;", "mMap", "t", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWidgetsListView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WidgetsListView.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListView\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,330:1\n1869#2:331\n1869#2,2:332\n1870#2:334\n1869#2,2:335\n1869#2,2:337\n1869#2,2:339\n*S KotlinDebug\n*F\n+ 1 WidgetsListView.kt\ncom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListView\n*L\n109#1:331\n110#1:332,2\n109#1:334\n131#1:335,2\n149#1:337,2\n173#1:339,2\n*E\n"})
/* loaded from: classes2.dex */
public final class WidgetsListView extends RecyclerView implements WidgetsListAdapter.b {
    public static final int u = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public WidgetsListAdapter mAdapter;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public ComplicationSlot mComplicationSlot;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public LiveWatchFaceEditor mEditor;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public WidgetsEditActivity mActivity;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public String mName;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean mThirdExpand;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean mEditing;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Lazy mEmptyBean;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy mSelfGroupBean;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Lazy mThirdGroupBean;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Lazy mMap;

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/WidgetsListView$b", "Ljava/util/Comparator;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/a;", "Lkotlin/Comparator;", "p0", "p1", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/a;Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/complication/a;)I", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b implements Comparator<ComplicationProviderAppImpl> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ComplicationProviderAppImpl p0, ComplicationProviderAppImpl p1) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p1, "p1");
            ol3 ol3Var = ol3.a;
            int iCompare = Intrinsics.compare(ol3Var.b(p0.getProviderComponentName()), ol3Var.b(p1.getProviderComponentName()));
            return iCompare != 0 ? iCompare : p0.getProviderComponentName().compareTo(p1.getProviderComponentName());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public WidgetsListView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final ProviderApp getMEmptyBean() {
        return (ProviderApp) this.mEmptyBean.getValue();
    }

    private final HashMap<String, Object> getMMap() {
        return (HashMap) this.mMap.getValue();
    }

    private final ProviderApp getMSelfGroupBean() {
        return (ProviderApp) this.mSelfGroupBean.getValue();
    }

    private final ProviderApp getMThirdGroupBean() {
        return (ProviderApp) this.mThirdGroupBean.getValue();
    }

    public static final ProviderApp l() {
        String string = jf8.a().getString(R$string.watch_face_widgets_empty);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return new ProviderApp(null, null, string, in1.c(BitmapFactory.decodeResource(jf8.a().getResources(), R$drawable.watch_face_widget_empty)), "empty", false, false, false, false, false, 995, null);
    }

    public static final HashMap m(WidgetsListView widgetsListView) {
        HashMap map = new HashMap();
        String str = widgetsListView.mName;
        if (str == null) {
            str = "";
        }
        map.put("module_item", str);
        return map;
    }

    public static final ProviderApp n() {
        ProviderApp.Companion companion = ProviderApp.INSTANCE;
        String string = jf8.a().getString(R$string.watch_face_official_complications);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return companion.c(string, true);
    }

    public static final ProviderApp o() {
        ProviderApp.Companion companion = ProviderApp.INSTANCE;
        String string = jf8.a().getString(R$string.watch_face_third_party_complications);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return companion.c(string, false);
    }

    public static final void p(WidgetsListView widgetsListView, HashMap map, DialogInterface dialogInterface, int i) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        widgetsListView.mThirdExpand = true;
        ComplicationSlot complicationSlot = widgetsListView.mComplicationSlot;
        Intrinsics.checkNotNull(complicationSlot);
        widgetsListView.setupData(complicationSlot);
        map.put("position1", "3");
        dxg.g("2002", map);
    }

    public static final void q(HashMap map, DialogInterface dialogInterface, int i) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        map.put("position1", "2");
        dxg.g("2002", map);
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.complication.WidgetsListAdapter.b
    public void b(@NotNull ProviderApp data) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(data, "data");
        ComplicationSlot complicationSlot = this.mComplicationSlot;
        if (complicationSlot != null) {
            if (Intrinsics.areEqual(data.getProviderComponentName(), "empty")) {
                LiveWatchFaceEditor liveWatchFaceEditor = this.mEditor;
                if (liveWatchFaceEditor != null) {
                    liveWatchFaceEditor.removeComplication(complicationSlot);
                    return;
                }
                return;
            }
            Iterator<T> it = complicationSlot.getProviderApps().iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (Intrinsics.areEqual(((ComplicationProviderApp) next).getPackageName(), data.getPackageName())) {
                        break;
                    }
                }
            }
            ComplicationProviderApp complicationProviderApp = (ComplicationProviderApp) next;
            if (complicationProviderApp == null) {
                return;
            }
            Iterator<T> it2 = complicationProviderApp.getProviders().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (Intrinsics.areEqual(((ComplicationProvider) next2).getComponentName(), data.getProviderComponentName())) {
                    obj = next2;
                    break;
                }
            }
            ComplicationProvider complicationProvider = (ComplicationProvider) obj;
            if (complicationProvider == null) {
                return;
            }
            LiveWatchFaceEditor liveWatchFaceEditor2 = this.mEditor;
            if (liveWatchFaceEditor2 != null) {
                liveWatchFaceEditor2.setComplication(complicationSlot, complicationProvider);
            }
            this.mEditing = true;
            WidgetsEditActivity widgetsEditActivity = this.mActivity;
            if (widgetsEditActivity != null) {
                widgetsEditActivity.l();
            }
            getMMap().put("module_name", complicationProvider.getName());
            getMMap().put(DBTableConstants.DisturbSleep.PACKAGE_NAME, complicationProviderApp.getPackageName());
            dxg.g("2002", getMMap());
        }
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.complication.WidgetsListAdapter.b
    public void e(@NotNull ProviderApp data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.mThirdExpand) {
            return;
        }
        String strJ = tkp.a(lo4.managerApi.getActiveNodeId()).j();
        if (TextUtils.isEmpty(strJ)) {
            return;
        }
        final HashMap map = new HashMap();
        map.put("moduleid", "3");
        new COUIAlertDialogBuilder(getContext()).setTitle(getContext().getString(R$string.watch_face_power_warning_tip_title)).setMessage(strJ).setPositiveButton(R$string.watch_face_power_warning_tip_continue, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.bsp
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WidgetsListView.p(this.i, map, dialogInterface, i);
            }
        }).setNegativeButton(R$string.watch_face_power_warning_tip_cancel, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.csp
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WidgetsListView.q(map, dialogInterface, i);
            }
        }).setCancelable(false).create().show();
        map.put("position1", "1");
        dxg.g("2000", map);
    }

    public final void setActivity(@NotNull WidgetsEditActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.mActivity = activity;
    }

    public final void setEditor(@NotNull LiveWatchFaceEditor editor) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        this.mEditor = editor;
    }

    public final void setName(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.mName = name;
    }

    public final void setupData(@NotNull ComplicationSlot complicationSlot) {
        Intrinsics.checkNotNullParameter(complicationSlot, "complicationSlot");
        if (this.mAdapter == null) {
            WidgetsListAdapter widgetsListAdapter = new WidgetsListAdapter(this, null, 2, null);
            this.mAdapter = widgetsListAdapter;
            setAdapter(widgetsListAdapter);
        }
        this.mComplicationSlot = complicationSlot;
        ArrayList<ComplicationProviderAppImpl> arrayList = new ArrayList();
        for (ComplicationProviderApp complicationProviderApp : complicationSlot.getProviderApps()) {
            Iterator<T> it = complicationProviderApp.getProviders().iterator();
            while (it.hasNext()) {
                arrayList.add(ComplicationProviderAppImpl.INSTANCE.a(complicationProviderApp, (ComplicationProvider) it.next()));
            }
        }
        CollectionsKt.sortWith(arrayList, new b());
        ArrayList<ComplicationProviderAppImpl> arrayList2 = new ArrayList();
        ArrayList<ComplicationProviderAppImpl> arrayList3 = new ArrayList();
        for (ComplicationProviderAppImpl complicationProviderAppImpl : arrayList) {
            if (ol3.a.a(complicationProviderAppImpl.getProviderComponentName()) == -1) {
                arrayList3.add(complicationProviderAppImpl);
            } else {
                arrayList2.add(complicationProviderAppImpl);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        getMEmptyBean().k(complicationSlot.getCurrentComplication().getType() == ComplicationType.TYPE_EMPTY || complicationSlot.getCurrentComplication().getType() == ComplicationType.TYPE_NOT_CONFIGURED);
        arrayList4.add(getMEmptyBean());
        String packageName = "";
        if (!arrayList2.isEmpty()) {
            arrayList4.add(getMSelfGroupBean());
            for (ComplicationProviderAppImpl complicationProviderAppImpl2 : arrayList2) {
                if (!Intrinsics.areEqual(complicationProviderAppImpl2.getPackageName(), packageName)) {
                    packageName = complicationProviderAppImpl2.getPackageName();
                    arrayList4.add(ProviderApp.INSTANCE.d(complicationProviderAppImpl2.getAppName(), complicationProviderAppImpl2.getPackageName()));
                }
                ProviderApp.Companion companion = ProviderApp.INSTANCE;
                ComplicationProvider provider = complicationSlot.getCurrentComplication().getProvider();
                arrayList4.add(companion.b(complicationProviderAppImpl2, true, Intrinsics.areEqual(provider != null ? provider.getComponentName() : null, complicationProviderAppImpl2.getProviderComponentName())));
            }
        }
        if (!arrayList3.isEmpty()) {
            getMThirdGroupBean().l(this.mThirdExpand);
            arrayList4.add(getMThirdGroupBean());
            if (this.mThirdExpand) {
                for (ComplicationProviderAppImpl complicationProviderAppImpl3 : arrayList3) {
                    if (!Intrinsics.areEqual(complicationProviderAppImpl3.getPackageName(), packageName)) {
                        String packageName2 = complicationProviderAppImpl3.getPackageName();
                        arrayList4.add(ProviderApp.INSTANCE.d(complicationProviderAppImpl3.getAppName(), complicationProviderAppImpl3.getPackageName()));
                        packageName = packageName2;
                    }
                    ProviderApp.Companion companion2 = ProviderApp.INSTANCE;
                    ComplicationProvider provider2 = complicationSlot.getCurrentComplication().getProvider();
                    arrayList4.add(companion2.b(complicationProviderAppImpl3, false, Intrinsics.areEqual(provider2 != null ? provider2.getComponentName() : null, complicationProviderAppImpl3.getProviderComponentName())));
                }
            }
        }
        WidgetsListAdapter widgetsListAdapter2 = this.mAdapter;
        if (widgetsListAdapter2 != null) {
            widgetsListAdapter2.submitList(arrayList4);
        }
        if (this.mEditing) {
            WidgetsEditActivity widgetsEditActivity = this.mActivity;
            if (widgetsEditActivity != null) {
                widgetsEditActivity.h();
            }
            this.mEditing = false;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public WidgetsListView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ WidgetsListView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public WidgetsListView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mEmptyBean = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.xrp
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WidgetsListView.l();
            }
        });
        this.mSelfGroupBean = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.yrp
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WidgetsListView.n();
            }
        });
        this.mThirdGroupBean = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.zrp
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WidgetsListView.o();
            }
        });
        this.mMap = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.asp
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return WidgetsListView.m(this.i);
            }
        });
        int iA = oth.a(context, 16.0f);
        setPadding(0, iA, 0, iA);
        setClipToPadding(false);
        setLayoutManager(new LinearLayoutManager(context, 1, false));
    }
}

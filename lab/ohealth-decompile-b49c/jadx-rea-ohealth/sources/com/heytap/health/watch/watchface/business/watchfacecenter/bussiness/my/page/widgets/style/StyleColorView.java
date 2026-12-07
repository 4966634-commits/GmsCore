package com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style;

import android.content.Context;
import android.util.AttributeSet;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.wear.companion.watchfaces.editor.LiveWatchFaceEditor;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.ComplicationsStyleOption;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.ComplicationsUserStyleSetting;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.ListStyleOption;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.ListUserStyleSetting;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.StyleOption;
import com.google.android.libraries.wear.companion.watchfaces.editor.styles.UserStyleSetting;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.WidgetsEditActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style.StyleColorAdapter;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style.StyleColorView;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.oth;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 H2\u00020\u00012\u00020\u0002:\u0001IB'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\u001c¢\u0006\u0004\b\u001a\u0010\u001dJ\u0017\u0010 \u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0018\u0010/\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00102\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\u0018\u00105\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00108\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010;\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010?\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R7\u0010G\u001a\u001e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020A0@j\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020A`B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F¨\u0006J"}, d2 = {"Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleColorView;", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleColorAdapter$b;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor;", "editor", "", "setEditor", "(Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor;)V", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/WidgetsEditActivity;", "activity", "setActivity", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/WidgetsEditActivity;)V", "", "name", "setName", "(Ljava/lang/String;)V", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/ListUserStyleSetting;", "styleSetting", "setupData", "(Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/ListUserStyleSetting;)V", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/ComplicationsUserStyleSetting;", "(Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/ComplicationsUserStyleSetting;)V", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/a;", "option", "c", "(Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/a;)V", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/StyleOption;", "styleOption", CmcdData.STREAMING_FORMAT_HLS, "(Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/StyleOption;)Ljava/lang/String;", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleColorAdapter;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/style/StyleColorAdapter;", "mAdapter", "j", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/ListUserStyleSetting;", "mListStyleSetting", "k", "Lcom/google/android/libraries/wear/companion/watchfaces/editor/styles/ComplicationsUserStyleSetting;", "mComplicationStyleSetting", CmcdData.STREAM_TYPE_LIVE, "Lcom/google/android/libraries/wear/companion/watchfaces/editor/LiveWatchFaceEditor;", "mEditor", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/my/page/widgets/WidgetsEditActivity;", "mActivity", "n", "Ljava/lang/String;", "mName", "o", "I", "mType", "", TtmlNode.TAG_P, "Z", "mEditing", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "q", "Lkotlin/Lazy;", "getMMap", "()Ljava/util/HashMap;", "mMap", "r", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class StyleColorView extends RecyclerView implements StyleColorAdapter.b {
    public static final int s = 8;

    /* renamed from: i, reason: from kotlin metadata */
    @Nullable
    public StyleColorAdapter mAdapter;

    /* renamed from: j, reason: from kotlin metadata */
    @Nullable
    public ListUserStyleSetting mListStyleSetting;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public ComplicationsUserStyleSetting mComplicationStyleSetting;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public LiveWatchFaceEditor mEditor;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public WidgetsEditActivity mActivity;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public String mName;

    /* renamed from: o, reason: from kotlin metadata */
    public int mType;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean mEditing;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy mMap;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StyleColorView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final HashMap<String, Object> getMMap() {
        return (HashMap) this.mMap.getValue();
    }

    public static final HashMap i(StyleColorView styleColorView) {
        HashMap map = new HashMap();
        String str = styleColorView.mName;
        if (str == null) {
            str = "";
        }
        map.put("module_item", str);
        return map;
    }

    @Override // com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style.StyleColorAdapter.b
    public void c(@NotNull StyleColorData option) {
        Intrinsics.checkNotNullParameter(option, "option");
        int i = this.mType;
        Object obj = null;
        UserStyleSetting userStyleSetting = i != 1 ? i != 2 ? null : this.mComplicationStyleSetting : this.mListStyleSetting;
        if (userStyleSetting != null) {
            Iterator<T> it = userStyleSetting.getOptions().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((StyleOption) next).getZzb().toString(), option.getId())) {
                    obj = next;
                    break;
                }
            }
            StyleOption styleOption = (StyleOption) obj;
            if (styleOption == null) {
                return;
            }
            try {
                LiveWatchFaceEditor liveWatchFaceEditor = this.mEditor;
                if (liveWatchFaceEditor != null) {
                    liveWatchFaceEditor.setStyle(userStyleSetting, styleOption);
                }
                this.mEditing = true;
                WidgetsEditActivity widgetsEditActivity = this.mActivity;
                if (widgetsEditActivity != null) {
                    widgetsEditActivity.l();
                }
                getMMap().put("module_name", h(styleOption));
                dxg.g("2002", getMMap());
            } catch (IllegalStateException unused) {
                iin.e(getContext().getString(R$string.watch_face_widgets_edit_error_tips));
                WidgetsEditActivity widgetsEditActivity2 = this.mActivity;
                if (widgetsEditActivity2 != null) {
                    widgetsEditActivity2.Qa();
                }
            }
        }
    }

    public final String h(StyleOption styleOption) {
        int i = this.mType;
        if (i == 1) {
            Intrinsics.checkNotNull(styleOption, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.watchfaces.editor.styles.ListStyleOption");
            return ((ListStyleOption) styleOption).getScreenReaderName();
        }
        if (i != 2) {
            return "";
        }
        Intrinsics.checkNotNull(styleOption, "null cannot be cast to non-null type com.google.android.libraries.wear.companion.watchfaces.editor.styles.ComplicationsStyleOption");
        return ((ComplicationsStyleOption) styleOption).getScreenReaderName();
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

    public final void setupData(@NotNull ListUserStyleSetting styleSetting) {
        Intrinsics.checkNotNullParameter(styleSetting, "styleSetting");
        if (this.mAdapter == null) {
            StyleColorAdapter styleColorAdapter = new StyleColorAdapter(this, null, 2, null);
            this.mAdapter = styleColorAdapter;
            setAdapter(styleColorAdapter);
        }
        this.mListStyleSetting = styleSetting;
        this.mType = 1;
        StyleColorAdapter styleColorAdapter2 = this.mAdapter;
        if (styleColorAdapter2 != null) {
            styleColorAdapter2.submitList(StyleColorData.INSTANCE.b(styleSetting));
        }
        if (this.mEditing) {
            this.mEditing = false;
            WidgetsEditActivity widgetsEditActivity = this.mActivity;
            if (widgetsEditActivity != null) {
                widgetsEditActivity.h();
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StyleColorView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ StyleColorView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public StyleColorView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mMap = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.fsl
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StyleColorView.i(this.i);
            }
        });
        int iA = oth.a(context, 16.0f);
        int iA2 = oth.a(context, 10.0f);
        setPadding(iA2, iA, iA2, 0);
        setClipToPadding(false);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(context, 5);
        gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.widgets.style.StyleColorView$1$1
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public int getSpanSize(int position) {
                StyleColorAdapter styleColorAdapter = this.a.mAdapter;
                if (styleColorAdapter != null) {
                    return styleColorAdapter.u(position);
                }
                return 1;
            }
        });
        setLayoutManager(gridLayoutManager);
    }

    public final void setupData(@NotNull ComplicationsUserStyleSetting styleSetting) {
        Intrinsics.checkNotNullParameter(styleSetting, "styleSetting");
        if (this.mAdapter == null) {
            StyleColorAdapter styleColorAdapter = new StyleColorAdapter(this, null, 2, null);
            this.mAdapter = styleColorAdapter;
            setAdapter(styleColorAdapter);
        }
        this.mComplicationStyleSetting = styleSetting;
        this.mType = 2;
        StyleColorAdapter styleColorAdapter2 = this.mAdapter;
        if (styleColorAdapter2 != null) {
            styleColorAdapter2.submitList(StyleColorData.INSTANCE.a(styleSetting));
        }
        if (this.mEditing) {
            this.mEditing = false;
            WidgetsEditActivity widgetsEditActivity = this.mActivity;
            if (widgetsEditActivity != null) {
                widgetsEditActivity.h();
            }
        }
    }
}

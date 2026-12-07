package com.heytap.health.watchface.business.creation.category.template.fragment;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.graphics.ColorUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.scrollview.COUIScrollView;
import com.coui.appcompat.seekbar.COUISectionSeekBar;
import com.coui.appcompat.seekbar.COUISeekBar;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.watch.watchface.R$drawable;
import com.heytap.health.watch.watchface.R$id;
import com.heytap.health.watch.watchface.R$layout;
import com.heytap.health.watch.watchface.business.view.ColorPickerView;
import com.heytap.health.watch.watchface.view.ColorPickerInvertSampling;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSource;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSourceCategory;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.DataSourceOption;
import com.heytap.health.watchface.business.creation.category.template.engine.parser.TemplateRect;
import com.heytap.health.watchface.business.creation.category.template.fragment.TextTabFragment;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateEditViewModel;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.color.TextColorTab;
import com.oplus.aiunit.vision.ColorChoice;
import com.oplus.aiunit.vision.FontChoice;
import com.oplus.aiunit.vision.TemplateConfig;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.TemplateTextState;
import com.oplus.aiunit.vision.TemplateUiSection;
import com.oplus.aiunit.vision.TemplateUiState;
import com.oplus.aiunit.vision.TextColorDecision;
import com.oplus.aiunit.vision.TextSlot;
import com.oplus.aiunit.vision.TextSlotCardItem;
import com.oplus.aiunit.vision.bg3;
import com.oplus.aiunit.vision.fla;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.n7n;
import com.oplus.aiunit.vision.nva;
import com.oplus.aiunit.vision.otm;
import com.oplus.aiunit.vision.q8n;
import com.oplus.aiunit.vision.qnm;
import com.oplus.aiunit.vision.w53;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 \u0087\u00012\u00020\u0001:\u0002\u0088\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001e\u0018\u00010\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0011\u0010!\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b!\u0010\"J\u0019\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u00142\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00140*H\u0002¢\u0006\u0004\b+\u0010,J\u0015\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u0004H\u0002¢\u0006\u0004\b1\u0010\u0003J\u000f\u00102\u001a\u00020\u0004H\u0002¢\u0006\u0004\b2\u0010\u0003J\u000f\u00103\u001a\u00020\u0004H\u0002¢\u0006\u0004\b3\u0010\u0003J!\u00106\u001a\u0004\u0018\u00010\b2\u0006\u00104\u001a\u00020\b2\u0006\u00105\u001a\u00020.H\u0002¢\u0006\u0004\b6\u00107J\u001f\u0010<\u001a\u00020\u00042\u0006\u00109\u001a\u0002082\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\u00042\u0006\u0010>\u001a\u00020\u0019H\u0002¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u0004H\u0002¢\u0006\u0004\bA\u0010\u0003J\u000f\u0010B\u001a\u00020\u0004H\u0002¢\u0006\u0004\bB\u0010\u0003J\u0017\u0010D\u001a\u00020\u00042\u0006\u0010C\u001a\u000208H\u0002¢\u0006\u0004\bD\u0010EJ\u001f\u0010H\u001a\u00020\u00192\u0006\u0010F\u001a\u0002082\u0006\u0010G\u001a\u000208H\u0002¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020\b2\u0006\u0010J\u001a\u00020\bH\u0002¢\u0006\u0004\bK\u0010LJ\u0017\u0010N\u001a\u00020\b2\u0006\u0010M\u001a\u00020\bH\u0002¢\u0006\u0004\bN\u0010LJ!\u0010R\u001a\u00020\u00042\u0006\u0010O\u001a\u0002082\b\u0010Q\u001a\u0004\u0018\u00010PH\u0016¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020\u0004H\u0016¢\u0006\u0004\bT\u0010\u0003J\u000f\u0010U\u001a\u00020\u0004H\u0016¢\u0006\u0004\bU\u0010\u0003J\u0015\u0010W\u001a\b\u0012\u0004\u0012\u00020V0-H\u0014¢\u0006\u0004\bW\u00100J\u0011\u0010Y\u001a\u0004\u0018\u00010XH\u0014¢\u0006\u0004\bY\u0010ZR\u001c\u0010_\u001a\b\u0012\u0004\u0012\u00020\\0[8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b]\u0010^R\u0016\u0010c\u001a\u00020`8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010g\u001a\u00020d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010k\u001a\u00020h8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010m\u001a\u00020d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bl\u0010fR\u0016\u0010q\u001a\u00020n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bo\u0010pR\u0016\u0010s\u001a\u00020d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\br\u0010fR\u0016\u0010w\u001a\u00020t8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bu\u0010vR\u0016\u0010y\u001a\u00020`8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bx\u0010bR\u0016\u0010}\u001a\u00020z8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b{\u0010|R\u0019\u0010\u0080\u0001\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001b\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u0019\u0010\u0086\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001¨\u0006\u0089\u0001"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/TextTabFragment;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/BaseTemplateTabFragment;", "<init>", "()V", "", "N2", "O2", "B2", "", "imageIndex", "Lcom/oplus/aiunit/vision/azm;", "d3", "(I)Lcom/oplus/aiunit/vision/azm;", "Lcom/oplus/aiunit/vision/n7n;", "palette", "Lcom/oplus/aiunit/vision/f2n;", "selectedState", "X1", "(Lcom/oplus/aiunit/vision/n7n;Lcom/oplus/aiunit/vision/f2n;)V", "pickSource", "", "paintHex", "Y1", "(ILjava/lang/String;)V", "id", "", "L2", "(Ljava/lang/String;)Z", "Lkotlin/Pair;", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Landroid/graphics/Bitmap;", "g3", "()Lkotlin/Pair;", "h3", "()Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateImageItem;", "Landroid/graphics/RectF;", "j3", "(Lcom/oplus/aiunit/vision/f2n;)Landroid/graphics/RectF;", "Lcom/oplus/aiunit/vision/x2n;", "state", "q3", "(Lcom/oplus/aiunit/vision/x2n;)Ljava/lang/String;", "", "t2", "()Ljava/util/Set;", "", "Lcom/oplus/aiunit/vision/s7n;", "n3", "()Ljava/util/List;", "w2", "b3", "a3", "slotIndex", "slot", "c3", "(ILcom/oplus/aiunit/vision/s7n;)Ljava/lang/Integer;", "Landroid/view/View;", "itemView", "Lcom/oplus/aiunit/vision/t7n;", "item", "N1", "(Landroid/view/View;Lcom/oplus/aiunit/vision/t7n;)V", "blocked", "B1", "(Z)V", "z2", "C1", TypedValues.AttributesType.S_TARGET, "l3", "(Landroid/view/View;)V", "child", "ancestor", "M2", "(Landroid/view/View;Landroid/view/View;)Z", "weight", "x2", "(I)I", "progress", "Y2", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onPause", "onDestroyView", "Lcom/oplus/aiunit/vision/w2n;", "l0", "", "D0", "()Ljava/lang/Object;", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/OptionPickerAdapter;", "Lcom/oplus/aiunit/vision/y38;", CmcdData.STREAM_TYPE_LIVE, "Lcom/heytap/health/watchface/business/creation/category/template/fragment/OptionPickerAdapter;", "fontAdapter", "Landroid/widget/LinearLayout;", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/widget/LinearLayout;", "slotContainer", "Landroid/widget/TextView;", "n", "Landroid/widget/TextView;", "fontTitleView", "Landroidx/recyclerview/widget/RecyclerView;", "o", "Landroidx/recyclerview/widget/RecyclerView;", "fontRecyclerView", TtmlNode.TAG_P, "weightTitleView", "Lcom/coui/appcompat/seekbar/COUISectionSeekBar;", "q", "Lcom/coui/appcompat/seekbar/COUISectionSeekBar;", "weightSeekBar", "r", "colorTitleView", "Lcom/heytap/health/watch/watchface/business/view/ColorPickerView;", CmcdData.STREAMING_FORMAT_SS, "Lcom/heytap/health/watch/watchface/business/view/ColorPickerView;", "textColorPicker", "t", "contentContainer", "Lcom/coui/appcompat/scrollview/COUIScrollView;", "u", "Lcom/coui/appcompat/scrollview/COUIScrollView;", "rootScrollView", "v", "Lcom/oplus/aiunit/vision/n7n;", "currentPalette", "w", "Ljava/lang/String;", "lastTextTabRefreshKey", "x", "I", "lastViewportHeight", "y", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/TextTabFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,770:1\n827#2:771\n855#2,2:772\n774#2:774\n865#2,2:775\n1617#2,9:777\n1869#2:786\n1870#2:788\n1626#2:789\n295#2,2:790\n1617#2,9:793\n1869#2:802\n1870#2:804\n1626#2:805\n295#2,2:807\n1869#2,2:809\n1869#2,2:811\n295#2,2:813\n1563#2:815\n1634#2,3:816\n774#2:819\n865#2,2:820\n1563#2:822\n1634#2,3:823\n1208#2,2:826\n1236#2,4:828\n1573#2:832\n1604#2,4:833\n1878#2,3:837\n295#2,2:840\n295#2,2:842\n1#3:787\n1#3:792\n1#3:803\n1#3:806\n*S KotlinDebug\n*F\n+ 1 TextTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/TextTabFragment\n*L\n258#1:771\n258#1:772,2\n259#1:774\n259#1:775,2\n260#1:777,9\n260#1:786\n260#1:788\n260#1:789\n273#1:790,2\n278#1:793,9\n278#1:802\n278#1:804\n278#1:805\n337#1:807,2\n378#1:809,2\n383#1:811,2\n394#1:813,2\n395#1:815\n395#1:816,3\n405#1:819\n405#1:820,2\n415#1:822\n415#1:823,3\n495#1:826,2\n495#1:828,4\n497#1:832\n497#1:833,4\n528#1:837,3\n558#1:840,2\n468#1:842,2\n260#1:787\n278#1:803\n*E\n"})
/* loaded from: classes2.dex */
public final class TextTabFragment extends BaseTemplateTabFragment {

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int z = 8;

    /* renamed from: l, reason: from kotlin metadata */
    public OptionPickerAdapter<FontChoice> fontAdapter;

    /* renamed from: m, reason: from kotlin metadata */
    public LinearLayout slotContainer;

    /* renamed from: n, reason: from kotlin metadata */
    public TextView fontTitleView;

    /* renamed from: o, reason: from kotlin metadata */
    public RecyclerView fontRecyclerView;

    /* renamed from: p, reason: from kotlin metadata */
    public TextView weightTitleView;

    /* renamed from: q, reason: from kotlin metadata */
    public COUISectionSeekBar weightSeekBar;

    /* renamed from: r, reason: from kotlin metadata */
    public TextView colorTitleView;

    /* renamed from: s, reason: from kotlin metadata */
    public ColorPickerView textColorPicker;

    /* renamed from: t, reason: from kotlin metadata */
    public LinearLayout contentContainer;

    /* renamed from: u, reason: from kotlin metadata */
    public COUIScrollView rootScrollView;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public n7n currentPalette;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public String lastTextTabRefreshKey;

    /* renamed from: x, reason: from kotlin metadata */
    public int lastViewportHeight;

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000eR\u0014\u0010\u0012\u001a\u00020\f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000eR\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/fragment/TextTabFragment$a;", "", "<init>", "()V", "", DBHealthReviewPlan.TITLE, "elementId", "Lcom/heytap/health/watchface/business/creation/category/template/fragment/TextTabFragment;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Ljava/lang/String;)Lcom/heytap/health/watchface/business/creation/category/template/fragment/TextTabFragment;", "TAG", "Ljava/lang/String;", "", "FONT_WEIGHT_MIN", "I", "FONT_WEIGHT_MAX", "FONT_WEIGHT_STEP", "FONT_WEIGHT_STEPS", "SLOT_INPUT_BG_ALPHA", "", "SLOT_INPUT_BG_RADIUS_DP", UserInfo.SEX_FEMALE, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchface.business.creation.category.template.fragment.TextTabFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final TextTabFragment a(@NotNull String title, @NotNull String elementId) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(elementId, "elementId");
            TextTabFragment textTabFragment = new TextTabFragment();
            Bundle bundle = new Bundle();
            bundle.putString("arg_title", title);
            bundle.putString("arg_element_id", elementId);
            textTabFragment.setArguments(bundle);
            return textTabFragment;
        }

        public Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class b {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TextColorTab.values().length];
            try {
                iArr[TextColorTab.AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TextColorTab.REVERSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TextColorTab.PRESET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TextColorTab.FIXED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ1\u0010\f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\nJ\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"com/heytap/health/watchface/business/creation/category/template/fragment/TextTabFragment$c", "Landroid/text/TextWatcher;", "", CmcdData.STREAMING_FORMAT_SS, "", TtmlNode.START, DataCollection.COUNT, TtmlNode.ANNOTATION_POSITION_AFTER, "", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", TtmlNode.ANNOTATION_POSITION_BEFORE, "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextTabFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/TextTabFragment$bindSlotItem$4\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,770:1\n295#2,2:771\n*S KotlinDebug\n*F\n+ 1 TextTabFragment.kt\ncom/heytap/health/watchface/business/creation/category/template/fragment/TextTabFragment$bindSlotItem$4\n*L\n637#1:771,2\n*E\n"})
    public static final class c implements TextWatcher {
        public final /* synthetic */ TextSlotCardItem j;

        public c(TextSlotCardItem textSlotCardItem) {
            this.j = textSlotCardItem;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            Object next;
            String fontId;
            String fontFamily;
            OptionPickerAdapter optionPickerAdapter = null;
            String string = s != null ? s.toString() : null;
            if (string == null) {
                string = "";
            }
            String str = string;
            List<TemplateTextState> listO = TextTabFragment.this.p0().g1().getValue().o();
            TextSlotCardItem textSlotCardItem = this.j;
            Iterator<T> it = listO.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (Intrinsics.areEqual(((TemplateTextState) next).getSlotId(), textSlotCardItem.getSlotId())) {
                        break;
                    }
                }
            }
            TemplateTextState templateTextState = (TemplateTextState) next;
            if (templateTextState == null) {
                hnp.g("TextTabFragment", "onTextChanged skip, missing slotId=" + this.j.getSlotId());
                return;
            }
            OptionPickerAdapter optionPickerAdapter2 = TextTabFragment.this.fontAdapter;
            if (optionPickerAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fontAdapter");
            } else {
                optionPickerAdapter = optionPickerAdapter2;
            }
            FontChoice fontChoice = (FontChoice) optionPickerAdapter.x();
            TemplateEditViewModel templateEditViewModelP0 = TextTabFragment.this.p0();
            String slotId = this.j.getSlotId();
            String colorHex = templateTextState.getColorHex();
            if (fontChoice == null || (fontId = fontChoice.getId()) == null) {
                fontId = templateTextState.getFontId();
            }
            String str2 = fontId;
            if (fontChoice == null || (fontFamily = fontChoice.b()) == null) {
                fontFamily = templateTextState.getFontFamily();
            }
            TemplateEditViewModel.o2(templateEditViewModelP0, slotId, str, colorHex, fontFamily, str2, null, templateTextState.getTextSize(), templateTextState.u(), templateTextState.v(), templateTextState.getRectW(), templateTextState.getRectH(), 32, null);
        }
    }

    @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\f¨\u0006\u000e"}, d2 = {"com/heytap/health/watchface/business/creation/category/template/fragment/TextTabFragment$d", "Lcom/coui/appcompat/seekbar/COUISeekBar$l;", "Lcom/coui/appcompat/seekbar/COUISeekBar;", "seekBar", "", "progress", "", "fromUser", "", "X6", "(Lcom/coui/appcompat/seekbar/COUISeekBar;IZ)V", "z9", "(Lcom/coui/appcompat/seekbar/COUISeekBar;)V", "y6", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class d implements COUISeekBar.l {
        public d() {
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.l
        public void X6(COUISeekBar seekBar, int progress, boolean fromUser) {
            Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.l
        public void y6(COUISeekBar seekBar) {
            Intrinsics.checkNotNullParameter(seekBar, "seekBar");
            if (TextTabFragment.this.F0()) {
                return;
            }
            TemplateEditViewModel.o2(TextTabFragment.this.p0(), TextTabFragment.this.p0().g1().getValue().getText().getSlotId(), null, null, null, null, Integer.valueOf(TextTabFragment.this.Y2(seekBar.getProgress())), null, null, null, null, null, 2014, null);
        }

        @Override // com.coui.appcompat.seekbar.COUISeekBar.l
        public void z9(COUISeekBar seekBar) {
            Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        }
    }

    public TextTabFragment() {
        super(R$layout.watch_face_fragment_template_tab_text);
    }

    public static final Unit E2(TextTabFragment textTabFragment, int i, int i2, int i3, int i4, float f) {
        if (textTabFragment.F0()) {
            return Unit.INSTANCE;
        }
        TemplateTextState text = textTabFragment.p0().g1().getValue().getText();
        ColorPickerView colorPickerView = textTabFragment.textColorPicker;
        if (colorPickerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textColorPicker");
            colorPickerView = null;
        }
        if (colorPickerView.V()) {
            textTabFragment.p0().N0(text.getSlotId(), i2);
            return Unit.INSTANCE;
        }
        if (i4 == 0) {
            textTabFragment.p0().l2(otm.a.a(i2));
        } else if (i4 == 1) {
            textTabFragment.p0().l2("AUTO");
        } else if (i4 == 3) {
            textTabFragment.p0().l2("REVERSED");
        }
        return Unit.INSTANCE;
    }

    public static final Bitmap G2(TextTabFragment textTabFragment) {
        Pair<TemplateImageItem, Bitmap> pairG3 = textTabFragment.g3();
        if (pairG3 != null) {
            return pairG3.getSecond();
        }
        return null;
    }

    public static final ColorPickerView.InvertSamplingSource H2(TextTabFragment textTabFragment) {
        RectF rectFJ3;
        TemplateImageItem templateImageItem;
        Bitmap origin;
        TemplateUiState value = textTabFragment.p0().g1().getValue();
        TemplatePreviewFrame templatePreviewFrameD3 = textTabFragment.d3(value.getSelectedPreviewPageIndex());
        if (templatePreviewFrameD3 == null || (rectFJ3 = textTabFragment.j3(value.getText())) == null || (templateImageItem = (TemplateImageItem) CollectionsKt.firstOrNull((List) templatePreviewFrameD3.e())) == null || (origin = templateImageItem.getOrigin()) == null) {
            return null;
        }
        if (origin.isRecycled()) {
            origin = null;
        }
        if (origin == null) {
            return null;
        }
        return new ColorPickerView.InvertSamplingSource(origin, rectFJ3, RangesKt.coerceAtLeast(templatePreviewFrameD3.getScreenWidth(), 1), RangesKt.coerceAtLeast(templatePreviewFrameD3.getScreenHeight(), 1));
    }

    public static final Unit J2(TextTabFragment textTabFragment) {
        COUIScrollView cOUIScrollView;
        ColorPickerView colorPickerView;
        COUIScrollView cOUIScrollView2 = textTabFragment.rootScrollView;
        if (cOUIScrollView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootScrollView");
            cOUIScrollView = null;
        } else {
            cOUIScrollView = cOUIScrollView2;
        }
        ColorPickerView colorPickerView2 = textTabFragment.textColorPicker;
        if (colorPickerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textColorPicker");
            colorPickerView = null;
        } else {
            colorPickerView = colorPickerView2;
        }
        BaseTemplateTabFragment.x0(textTabFragment, cOUIScrollView, colorPickerView, 0, 4, null);
        return Unit.INSTANCE;
    }

    public static final boolean K2(TextTabFragment textTabFragment, int i) {
        if (textTabFragment.F0()) {
            return true;
        }
        if (i == 1) {
            textTabFragment.p0().l2("AUTO");
            return true;
        }
        if (i != 3) {
            return false;
        }
        textTabFragment.p0().l2("REVERSED");
        return true;
    }

    public static final void L1(TextTabFragment textTabFragment, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        if (view.getHeight() == textTabFragment.lastViewportHeight) {
            return;
        }
        textTabFragment.lastViewportHeight = view.getHeight();
        LinearLayout linearLayout = textTabFragment.slotContainer;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("slotContainer");
            linearLayout = null;
        }
        View viewFindFocus = linearLayout.findFocus();
        EditText editText = viewFindFocus instanceof EditText ? (EditText) viewFindFocus : null;
        if (editText == null) {
            return;
        }
        textTabFragment.l3(editText);
    }

    public static final View P2(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R$layout.watch_face_item_template_text_font, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    public static final void R1(TextTabFragment textTabFragment, EditText editText, TextSlotCardItem textSlotCardItem, View view) {
        if (textTabFragment.F0()) {
            return;
        }
        if (!editText.isFocused()) {
            editText.requestFocus();
            return;
        }
        textTabFragment.p0().Z1(textSlotCardItem.getSlotId());
        textTabFragment.a3();
        fla.b(editText);
    }

    public static final void S1(TextTabFragment textTabFragment, final EditText editText, TextSlotCardItem textSlotCardItem, View view, boolean z2) {
        if (z2) {
            if (textTabFragment.F0()) {
                editText.clearFocus();
                return;
            }
            textTabFragment.p0().Z1(textSlotCardItem.getSlotId());
            textTabFragment.a3();
            Intrinsics.checkNotNull(editText);
            textTabFragment.l3(editText);
            editText.post(new Runnable() { // from class: com.oplus.aiunit.vision.f8n
                @Override // java.lang.Runnable
                public final void run() {
                    TextTabFragment.U1(editText);
                }
            });
        }
    }

    public static final Unit S2(View itemView, FontChoice item, boolean z2) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(item, "item");
        TextView textView = (TextView) itemView.findViewById(R$id.tv_template_font_preview);
        Typeface typefaceD = item.d();
        if (typefaceD == null) {
            typefaceD = Typeface.DEFAULT;
        }
        textView.setTypeface(typefaceD);
        itemView.setBackgroundResource(z2 ? R$drawable.watch_face_template_text_font_item_bg_selected : R$drawable.watch_face_template_text_font_item_bg_unselected);
        return Unit.INSTANCE;
    }

    public static final String T2(FontChoice it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    public static final void U1(EditText editText) {
        if (editText.isAttachedToWindow()) {
            fla.b(editText);
        }
    }

    public static final Unit U2(TextTabFragment textTabFragment, FontChoice it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!textTabFragment.F0()) {
            TemplateTextState text = textTabFragment.p0().g1().getValue().getText();
            TemplateEditViewModel.o2(textTabFragment.p0(), text.getSlotId(), null, null, it.b(), it.getId(), null, null, null, null, null, null, 2022, null);
        }
        return Unit.INSTANCE;
    }

    public static final boolean Z1(TextTabFragment textTabFragment, Object obj) {
        n7n n7nVar = obj instanceof n7n ? (n7n) obj : null;
        if (n7nVar == null) {
            return false;
        }
        return n7nVar.l(textTabFragment.p0().g1().getValue().getText().getSlotId());
    }

    public static final Unit h2(TextTabFragment textTabFragment, Object obj) {
        OptionPickerAdapter<FontChoice> optionPickerAdapter = null;
        n7n n7nVar = obj instanceof n7n ? (n7n) obj : null;
        if (n7nVar != null) {
            w53<FontChoice> w53VarC = n7nVar.c(textTabFragment.p0().g1().getValue().getText().getSlotId());
            String fontId = textTabFragment.p0().g1().getValue().getText().getFontId();
            if (fontId == null) {
                fontId = w53VarC.getDefaultId();
            }
            OptionPickerAdapter<FontChoice> optionPickerAdapter2 = textTabFragment.fontAdapter;
            if (optionPickerAdapter2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fontAdapter");
            } else {
                optionPickerAdapter = optionPickerAdapter2;
            }
            optionPickerAdapter.y(w53VarC, fontId);
        }
        return Unit.INSTANCE;
    }

    public static final boolean m2(Object obj) {
        return false;
    }

    public static final void m3(View view, TextTabFragment textTabFragment, COUIScrollView cOUIScrollView) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (view.isAttachedToWindow() && textTabFragment.M2(view, cOUIScrollView)) {
            Object parent = view.getParent();
            View view2 = parent instanceof View ? (View) parent : null;
            if (view2 != null) {
                view = view2;
            }
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            view.getLocationOnScreen(iArr);
            cOUIScrollView.getLocationOnScreen(iArr2);
            int height = (iArr[1] + view.getHeight()) - (iArr2[1] + cOUIScrollView.getHeight());
            if (height > 0) {
                View childAt = cOUIScrollView.getChildAt(0);
                cOUIScrollView.scrollTo(0, RangesKt.coerceIn(cOUIScrollView.getScrollY() + height, 0, childAt == null ? 0 : RangesKt.coerceAtLeast(childAt.getHeight() - cOUIScrollView.getHeight(), 0)));
            }
        }
    }

    public static final Unit n2(TextTabFragment textTabFragment, Object obj) {
        Integer fontWeight = textTabFragment.p0().g1().getValue().getText().getFontWeight();
        int iIntValue = fontWeight != null ? fontWeight.intValue() : 400;
        COUISectionSeekBar cOUISectionSeekBar = textTabFragment.weightSeekBar;
        if (cOUISectionSeekBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("weightSeekBar");
            cOUISectionSeekBar = null;
        }
        cOUISectionSeekBar.setProgress(textTabFragment.x2(iIntValue));
        return Unit.INSTANCE;
    }

    public static final boolean p2(TextTabFragment textTabFragment, Object obj) {
        Object next;
        TemplateUiState value = textTabFragment.p0().g1().getValue();
        String selectedTextSlotId = value.getSelectedTextSlotId();
        if (selectedTextSlotId == null) {
            selectedTextSlotId = value.getText().getSlotId();
        }
        Iterator<T> it = value.o().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((TemplateTextState) next).getSlotId(), selectedTextSlotId)) {
                break;
            }
        }
        TemplateTextState text = (TemplateTextState) next;
        if (text == null) {
            text = value.getText();
        }
        if (!text.getSupportColor()) {
            return false;
        }
        n7n n7nVar = obj instanceof n7n ? (n7n) obj : null;
        return n7nVar != null && n7nVar.k(selectedTextSlotId);
    }

    public static final Unit s2(TextTabFragment textTabFragment, Object obj) {
        n7n n7nVar = obj instanceof n7n ? (n7n) obj : null;
        if (n7nVar != null) {
            textTabFragment.X1(n7nVar, textTabFragment.p0().g1().getValue().getText());
        }
        return Unit.INSTANCE;
    }

    public final void B1(boolean blocked) {
        LinearLayout linearLayout = this.slotContainer;
        if (linearLayout == null) {
            return;
        }
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("slotContainer");
            linearLayout = null;
        }
        int childCount = linearLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            LinearLayout linearLayout2 = this.slotContainer;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("slotContainer");
                linearLayout2 = null;
            }
            EditText editText = (EditText) linearLayout2.getChildAt(i).findViewById(R$id.et_template_text_slot_content);
            if (editText != null) {
                editText.setFocusable(!blocked);
                editText.setFocusableInTouchMode(!blocked);
                editText.setCursorVisible(!blocked);
                if (blocked) {
                    editText.clearFocus();
                }
            }
        }
        if (blocked) {
            z2();
        }
    }

    public final void B2() {
        ColorPickerView colorPickerView = this.textColorPicker;
        ColorPickerView colorPickerView2 = null;
        if (colorPickerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textColorPicker");
            colorPickerView = null;
        }
        colorPickerView.setOnColorPickedDetailListener(new Function5() { // from class: com.oplus.aiunit.vision.z7n
            @Override // kotlin.jvm.functions.Function5
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                return TextTabFragment.E2(this.i, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), ((Integer) obj3).intValue(), ((Integer) obj4).intValue(), ((Float) obj5).floatValue());
            }
        });
        ColorPickerView colorPickerView3 = this.textColorPicker;
        if (colorPickerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textColorPicker");
            colorPickerView3 = null;
        }
        colorPickerView3.setEyedropperBitmapProvider(new Function0() { // from class: com.oplus.aiunit.vision.a8n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TextTabFragment.G2(this.i);
            }
        });
        ColorPickerView colorPickerView4 = this.textColorPicker;
        if (colorPickerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textColorPicker");
            colorPickerView4 = null;
        }
        colorPickerView4.setInvertSamplingSourceProvider(new Function0() { // from class: com.oplus.aiunit.vision.b8n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TextTabFragment.H2(this.i);
            }
        });
        ColorPickerView colorPickerView5 = this.textColorPicker;
        if (colorPickerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textColorPicker");
            colorPickerView5 = null;
        }
        colorPickerView5.setOnListTonePickedListener(new Function0() { // from class: com.oplus.aiunit.vision.c8n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TextTabFragment.J2(this.i);
            }
        });
        ColorPickerView colorPickerView6 = this.textColorPicker;
        if (colorPickerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textColorPicker");
        } else {
            colorPickerView2 = colorPickerView6;
        }
        colorPickerView2.setOnToolActionRequestedListener(new Function1() { // from class: com.oplus.aiunit.vision.d8n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TextTabFragment.K2(this.i, ((Integer) obj).intValue()));
            }
        });
    }

    public final void C1() {
        COUIScrollView cOUIScrollView = this.rootScrollView;
        if (cOUIScrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootScrollView");
            cOUIScrollView = null;
        }
        cOUIScrollView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.oplus.aiunit.vision.e8n
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                TextTabFragment.L1(this.i, view, i, i2, i3, i4, i5, i6, i7, i8);
            }
        });
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.fragment.BaseTemplateTabFragment
    @Nullable
    /* renamed from: D0 */
    public Object getCurrentPalette() {
        return this.currentPalette;
    }

    public final boolean L2(String id) {
        if (id == null || StringsKt.isBlank(id)) {
            return false;
        }
        return StringsKt.equals(id, "AUTO", true) || StringsKt.equals(id, "REVERSED", true) || StringsKt.equals(id, "PICK", true);
    }

    public final boolean M2(View child, View ancestor) {
        do {
            Object parent = child != null ? child.getParent() : null;
            child = parent instanceof View ? (View) parent : null;
            if (child == null) {
                return false;
            }
        } while (child != ancestor);
        return true;
    }

    public final void N1(View itemView, final TextSlotCardItem item) {
        TextView textView = (TextView) itemView.findViewById(R$id.tv_template_text_slot_title);
        final EditText editText = (EditText) itemView.findViewById(R$id.et_template_text_slot_content);
        TextView textView2 = (TextView) itemView.findViewById(R$id.tv_template_text_slot_counter);
        View viewFindViewById = itemView.findViewById(R$id.layout_template_text_slot_input);
        ImageView imageView = (ImageView) itemView.findViewById(R$id.iv_template_text_slot_icon);
        ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
        LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.topMargin = item.getIsFirst() ? 0 : q8n.b(this, 18);
            textView.setLayoutParams(layoutParams2);
        }
        itemView.setTag(item.getSlotId());
        textView.setText(item.getTitle());
        viewFindViewById.setAlpha(item.getIsSelected() ? 1.0f : 0.92f);
        String text = item.getText();
        if (text == null) {
            text = "";
        }
        if (!Intrinsics.areEqual(editText.getText().toString(), text)) {
            editText.setText(text);
            Editable text2 = editText.getText();
            editText.setSelection(text2 != null ? text2.length() : 0);
        }
        editText.setFilters(new InputFilter[0]);
        textView2.setVisibility(8);
        if (item.getLinkedImageBgColor() != null) {
            int alphaComponent = ColorUtils.setAlphaComponent(item.getLinkedImageBgColor().intValue(), 31);
            float f = viewFindViewById.getResources().getDisplayMetrics().density * 16.0f;
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(f);
            gradientDrawable.setColor(alphaComponent);
            viewFindViewById.setBackground(gradientDrawable);
            imageView.setImageTintList(ColorStateList.valueOf(item.getLinkedImageBgColor().intValue()));
        } else {
            viewFindViewById.setBackgroundResource(R$drawable.watch_face_template_text_input_bg);
            imageView.setImageTintList(null);
        }
        itemView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.x7n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TextTabFragment.R1(this.i, editText, item, view);
            }
        });
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.oplus.aiunit.vision.y7n
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z2) {
                TextTabFragment.S1(this.i, editText, item, view, z2);
            }
        });
        editText.addTextChangedListener(new c(item));
    }

    public final void N2() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new TextTabFragment$observeTemplateUi$1(this, null), 3, null);
    }

    public final void O2() {
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new TextTabFragment$observeTransferring$1(this, null), 3, null);
    }

    public final void X1(n7n palette, TemplateTextState selectedState) {
        Object next;
        int iC;
        Integer argb;
        ColorChoice colorChoice;
        TextColorDecision textColorDecisionN1 = p0().N1(selectedState.getSlotId());
        ColorPickerView colorPickerView = this.textColorPicker;
        ColorPickerView colorPickerView2 = null;
        if (colorPickerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textColorPicker");
            colorPickerView = null;
        }
        colorPickerView.m0(textColorDecisionN1 != null && textColorDecisionN1.getShowAuto(), textColorDecisionN1 != null && textColorDecisionN1.getShowReversed(), false);
        w53<ColorChoice> w53VarD = palette.d();
        ArrayList arrayList = new ArrayList();
        for (ColorChoice colorChoice2 : w53VarD) {
            if (!L2(colorChoice2.getId())) {
                arrayList.add(colorChoice2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((ColorChoice) obj).getArgb() != null) {
                arrayList2.add(obj);
            }
        }
        ColorPickerView colorPickerView3 = this.textColorPicker;
        if (colorPickerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textColorPicker");
            colorPickerView3 = null;
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            Integer argb2 = ((ColorChoice) it.next()).getArgb();
            if (argb2 != null) {
                arrayList3.add(argb2);
            }
        }
        colorPickerView3.o0(arrayList3);
        if (textColorDecisionN1 == null) {
            return;
        }
        int i = b.$EnumSwitchMapping$0[textColorDecisionN1.getTab().ordinal()];
        if (i == 1) {
            Y1(1, textColorDecisionN1.getPaintHex());
            return;
        }
        if (i == 2) {
            Y1(3, textColorDecisionN1.getPaintHex());
            return;
        }
        if (i != 3) {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            ColorPickerView colorPickerView4 = this.textColorPicker;
            if (colorPickerView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textColorPicker");
            } else {
                colorPickerView2 = colorPickerView4;
            }
            colorPickerView2.L(new ColorPickerView.PickerState(otm.a.c(textColorDecisionN1.getPaintHex()), -1, 0, 1.0f));
            return;
        }
        Iterator it2 = arrayList2.iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                if (Intrinsics.areEqual(((ColorChoice) next).getId(), textColorDecisionN1.getSelectedOptionId())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ColorChoice colorChoice3 = (ColorChoice) next;
        otm otmVar = otm.a;
        Integer numC = otmVar.c(textColorDecisionN1.getPaintHex());
        if (numC == null) {
            numC = colorChoice3 != null ? otmVar.c(colorChoice3.c()) : null;
        }
        if (numC != null) {
            int iIntValue = numC.intValue();
            bg3 bg3Var = bg3.a;
            ArrayList arrayList4 = new ArrayList();
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                Integer argb3 = ((ColorChoice) it3.next()).getArgb();
                if (argb3 != null) {
                    arrayList4.add(argb3);
                }
            }
            iC = bg3.c(bg3Var, arrayList4, iIntValue, 0.0f, 4, null);
        } else {
            iC = -1;
        }
        Integer numValueOf = Integer.valueOf(iC);
        if (numValueOf.intValue() < 0) {
            numValueOf = null;
        }
        if (numValueOf != null && (colorChoice = (ColorChoice) CollectionsKt.getOrNull(arrayList2, numValueOf.intValue())) != null) {
            colorChoice3 = colorChoice;
        }
        ColorPickerView colorPickerView5 = this.textColorPicker;
        if (colorPickerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textColorPicker");
        } else {
            colorPickerView2 = colorPickerView5;
        }
        if (colorChoice3 == null || (argb = colorChoice3.getArgb()) == null) {
            argb = numC;
        }
        colorPickerView2.L(new ColorPickerView.PickerState(argb, colorChoice3 != null ? arrayList2.indexOf(colorChoice3) : -1, 0, numC != null ? bg3.a.a(numC.intValue()) : 1.0f));
    }

    public final void Y1(int pickSource, String paintHex) {
        ColorPickerView colorPickerView = this.textColorPicker;
        if (colorPickerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textColorPicker");
            colorPickerView = null;
        }
        colorPickerView.L(new ColorPickerView.PickerState(otm.a.c(paintHex), -1, pickSource, 1.0f));
    }

    public final int Y2(int progress) {
        return (RangesKt.coerceIn(progress, 0, 8) * 100) + 100;
    }

    public final void a3() {
        t0();
        TemplateTextState text = p0().g1().getValue().getText();
        OptionPickerAdapter<FontChoice> optionPickerAdapter = this.fontAdapter;
        COUISectionSeekBar cOUISectionSeekBar = null;
        if (optionPickerAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fontAdapter");
            optionPickerAdapter = null;
        }
        optionPickerAdapter.z(text.getFontId());
        COUISectionSeekBar cOUISectionSeekBar2 = this.weightSeekBar;
        if (cOUISectionSeekBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("weightSeekBar");
        } else {
            cOUISectionSeekBar = cOUISectionSeekBar2;
        }
        Integer fontWeight = text.getFontWeight();
        cOUISectionSeekBar.setProgress(x2(fontWeight != null ? fontWeight.intValue() : 400));
    }

    public final void b3() {
        String text;
        TemplateUiState value = p0().g1().getValue();
        qnm qnmVarC1 = p0().c1();
        if (this.currentPalette == null) {
            return;
        }
        List<TextSlot> listN3 = n3();
        LinearLayout linearLayout = this.slotContainer;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("slotContainer");
            linearLayout = null;
        }
        linearLayout.removeAllViews();
        if (listN3.isEmpty()) {
            return;
        }
        String selectedTextSlotId = value.getSelectedTextSlotId();
        if (selectedTextSlotId == null) {
            selectedTextSlotId = value.getText().getSlotId();
        }
        List<TemplateTextState> listO = value.o();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(listO, 10)), 16));
        for (Object obj : listO) {
            linkedHashMap.put(((TemplateTextState) obj).getSlotId(), obj);
        }
        String dataSourceCategoryId = value.getDataSourceCategoryId();
        List<TextSlot> list = listN3;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj2 : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TextSlot textSlot = (TextSlot) obj2;
            TemplateTextState templateTextState = (TemplateTextState) linkedHashMap.get(textSlot.getSlotId());
            nva nvaVar = nva.a;
            DataSourceOption dataSourceOptionK = nvaVar.k(qnmVarC1, dataSourceCategoryId, i);
            String strL = nvaVar.e(qnmVarC1) ? nvaVar.l(qnmVarC1, dataSourceOptionK) : textSlot.getSlotName();
            if (nvaVar.e(qnmVarC1)) {
                if (templateTextState == null) {
                    templateTextState = new TemplateTextState(null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, null, null, false, false, 33554431, null);
                }
                text = nvaVar.h(templateTextState, dataSourceOptionK, qnmVarC1);
            } else if (templateTextState == null || (text = templateTextState.getText()) == null) {
                text = textSlot.getText();
            }
            arrayList.add(new TextSlotCardItem(textSlot.getSlotId(), strL, text, Intrinsics.areEqual(textSlot.getSlotId(), selectedTextSlotId), false, c3(i, textSlot)));
            i = i2;
        }
        nva nvaVar2 = nva.a;
        int i3 = 0;
        for (Object obj3 : nvaVar2.d(nvaVar2.e(qnmVarC1), arrayList)) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            TextSlotCardItem textSlotCardItem = (TextSlotCardItem) obj3;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(requireContext());
            int i5 = R$layout.watch_face_item_template_text_slot;
            LinearLayout linearLayout2 = this.slotContainer;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("slotContainer");
                linearLayout2 = null;
            }
            View viewInflate = layoutInflaterFrom.inflate(i5, (ViewGroup) linearLayout2, false);
            Intrinsics.checkNotNull(viewInflate);
            N1(viewInflate, TextSlotCardItem.b(textSlotCardItem, null, null, null, false, i3 == 0, null, 47, null));
            LinearLayout linearLayout3 = this.slotContainer;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("slotContainer");
                linearLayout3 = null;
            }
            linearLayout3.addView(viewInflate);
            i3 = i4;
        }
        B1(p0().f1().getValue().booleanValue());
    }

    public final Integer c3(int slotIndex, TextSlot slot) {
        Object next;
        String bgColor;
        nva nvaVar = nva.a;
        if (nvaVar.e(p0().c1())) {
            String strO = nvaVar.o((TemplateImageItem) CollectionsKt.getOrNull(p0().g1().getValue().getImage().b(), slotIndex), (TemplateTextState) CollectionsKt.getOrNull(p0().g1().getValue().o(), slotIndex));
            if (strO != null) {
                return otm.a.c(strO);
            }
            return null;
        }
        String relatedId = slot.getRelatedId();
        if (relatedId != null) {
            if (StringsKt.isBlank(relatedId)) {
                relatedId = null;
            }
            if (relatedId != null) {
                Iterator<T> it = p0().g1().getValue().getImage().b().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    TemplateImageItem templateImageItem = (TemplateImageItem) next;
                    String relatedId2 = templateImageItem.getRelatedId();
                    if (relatedId2 == null) {
                        relatedId2 = templateImageItem.getDataSourceId();
                    }
                    if (relatedId2 != null && Intrinsics.areEqual(relatedId2, relatedId)) {
                        break;
                    }
                }
                TemplateImageItem templateImageItem2 = (TemplateImageItem) next;
                if (templateImageItem2 != null && (bgColor = templateImageItem2.getBgColor()) != null) {
                    return otm.a.c(bgColor);
                }
            }
        }
        return null;
    }

    public final TemplatePreviewFrame d3(int imageIndex) {
        List<TemplatePreviewFrame> value = p0().a1().getValue();
        if (value.isEmpty()) {
            return null;
        }
        return value.size() == 1 ? (TemplatePreviewFrame) CollectionsKt.first((List) value) : (TemplatePreviewFrame) CollectionsKt.getOrNull(value, imageIndex);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair<TemplateImageItem, Bitmap> g3() {
        TemplateImageItem templateImageItemH3 = h3();
        if (templateImageItemH3 == null) {
            return null;
        }
        Bitmap origin = templateImageItemH3.getOrigin();
        if (origin == null) {
            origin = templateImageItemH3.getDofBitmap();
            if (origin == null || origin.isRecycled()) {
                origin = null;
            }
            if (origin == null) {
                return null;
            }
        } else {
            if (origin.isRecycled()) {
                origin = null;
            }
            if (origin == null) {
            }
        }
        return TuplesKt.to(templateImageItemH3, origin);
    }

    public final TemplateImageItem h3() {
        TemplateUiState value = p0().g1().getValue();
        TemplateTextState text = value.getText();
        String relatedId = text.getRelatedId();
        Object obj = null;
        if (relatedId == null || StringsKt.isBlank(relatedId)) {
            relatedId = null;
        }
        String dataSourceId = text.getDataSourceId();
        if (dataSourceId == null || StringsKt.isBlank(dataSourceId)) {
            dataSourceId = null;
        }
        for (Object obj2 : value.getImage().b()) {
            TemplateImageItem templateImageItem = (TemplateImageItem) obj2;
            String relatedId2 = templateImageItem.getRelatedId();
            if (relatedId2 == null || StringsKt.isBlank(relatedId2)) {
                relatedId2 = null;
            }
            String dataSourceId2 = templateImageItem.getDataSourceId();
            if (dataSourceId2 == null || StringsKt.isBlank(dataSourceId2)) {
                dataSourceId2 = null;
            }
            if ((relatedId != null && Intrinsics.areEqual(relatedId, relatedId2)) || (dataSourceId != null && Intrinsics.areEqual(dataSourceId, dataSourceId2))) {
                obj = obj2;
                break;
            }
        }
        TemplateImageItem templateImageItem2 = (TemplateImageItem) obj;
        return templateImageItem2 == null ? (TemplateImageItem) CollectionsKt.firstOrNull((List) value.getImage().b()) : templateImageItem2;
    }

    public final RectF j3(TemplateTextState selectedState) {
        TextSlot textSlotM;
        TemplateRect rect;
        Float fU = selectedState.u();
        Float fV = selectedState.v();
        Float rectW = selectedState.getRectW();
        Float rectH = selectedState.getRectH();
        if (fU != null && fV != null && rectW != null && rectH != null && rectW.floatValue() > 0.0f && rectH.floatValue() > 0.0f) {
            return ColorPickerInvertSampling.a.g(fU.floatValue(), fV.floatValue(), rectW.floatValue(), rectH.floatValue());
        }
        n7n n7nVar = this.currentPalette;
        if (n7nVar == null || (textSlotM = n7nVar.m(selectedState.getSlotId())) == null || (rect = textSlotM.getRect()) == null || rect.getW() <= 0 || rect.getH() <= 0) {
            return null;
        }
        return ColorPickerInvertSampling.a.h(rect.getX(), rect.getY(), rect.getW(), rect.getH());
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.fragment.BaseTemplateTabFragment
    @NotNull
    public List<TemplateUiSection> l0() {
        TextView textView = this.fontTitleView;
        ColorPickerView colorPickerView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fontTitleView");
            textView = null;
        }
        RecyclerView recyclerView = this.fontRecyclerView;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fontRecyclerView");
            recyclerView = null;
        }
        TemplateUiSection templateUiSection = new TemplateUiSection("text_fonts", CollectionsKt.listOf((Object[]) new View[]{textView, recyclerView}), new Function1() { // from class: com.oplus.aiunit.vision.w7n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TextTabFragment.Z1(this.i, obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.h8n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TextTabFragment.h2(this.i, obj);
            }
        }, null, null, 48, null);
        TextView textView2 = this.weightTitleView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("weightTitleView");
            textView2 = null;
        }
        COUISectionSeekBar cOUISectionSeekBar = this.weightSeekBar;
        if (cOUISectionSeekBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("weightSeekBar");
            cOUISectionSeekBar = null;
        }
        TemplateUiSection templateUiSection2 = new TemplateUiSection("text_weights", CollectionsKt.listOf((Object[]) new View[]{textView2, cOUISectionSeekBar}), new Function1() { // from class: com.oplus.aiunit.vision.i8n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TextTabFragment.m2(obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.j8n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TextTabFragment.n2(this.i, obj);
            }
        }, null, null, 48, null);
        TextView textView3 = this.colorTitleView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("colorTitleView");
            textView3 = null;
        }
        ColorPickerView colorPickerView2 = this.textColorPicker;
        if (colorPickerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("textColorPicker");
        } else {
            colorPickerView = colorPickerView2;
        }
        return CollectionsKt.listOf((Object[]) new TemplateUiSection[]{templateUiSection, templateUiSection2, new TemplateUiSection("text_colors", CollectionsKt.listOf((Object[]) new View[]{textView3, colorPickerView}), new Function1() { // from class: com.oplus.aiunit.vision.k8n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TextTabFragment.p2(this.i, obj));
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.l8n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TextTabFragment.s2(this.i, obj);
            }
        }, null, null, 48, null)});
    }

    public final void l3(final View target) {
        final COUIScrollView cOUIScrollView = this.rootScrollView;
        if (cOUIScrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootScrollView");
            cOUIScrollView = null;
        }
        cOUIScrollView.post(new Runnable() { // from class: com.oplus.aiunit.vision.g8n
            @Override // java.lang.Runnable
            public final void run() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException, InvocationTargetException {
                TextTabFragment.m3(target, this, cOUIScrollView);
            }
        });
    }

    public final List<TextSlot> n3() {
        n7n n7nVar = this.currentPalette;
        if (n7nVar == null) {
            return CollectionsKt.emptyList();
        }
        if (nva.a.e(p0().c1())) {
            return n7nVar.j();
        }
        Set<String> setT2 = t2();
        if (setT2.isEmpty()) {
            return n7nVar.j();
        }
        List<TextSlot> listJ = n7nVar.j();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listJ) {
            TextSlot textSlot = (TextSlot) obj;
            String relatedId = textSlot.getRelatedId();
            String str = null;
            if (relatedId == null || StringsKt.isBlank(relatedId)) {
                relatedId = null;
            }
            String dataSourceId = textSlot.getDataSourceId();
            if (dataSourceId != null && !StringsKt.isBlank(dataSourceId)) {
                str = dataSourceId;
            }
            if ((relatedId != null && setT2.contains(relatedId)) || (str != null && setT2.contains(str))) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        ColorPickerView colorPickerView = this.textColorPicker;
        if (colorPickerView != null) {
            if (colorPickerView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("textColorPicker");
                colorPickerView = null;
            }
            colorPickerView.f0();
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        z2();
        super.onPause();
    }

    @Override // com.heytap.health.watchface.business.creation.category.template.fragment.BaseTemplateTabFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(R$id.sv_text_tab);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.rootScrollView = (COUIScrollView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R$id.layout_template_text_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.contentContainer = (LinearLayout) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R$id.layout_template_text_slots);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.slotContainer = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R$id.tv_template_text_font_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.fontTitleView = (TextView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(R$id.rv_template_text_fonts);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.fontRecyclerView = (RecyclerView) viewFindViewById5;
        View viewFindViewById6 = view.findViewById(R$id.tv_template_text_weight_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.weightTitleView = (TextView) viewFindViewById6;
        View viewFindViewById7 = view.findViewById(R$id.sb_template_text_weight);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.weightSeekBar = (COUISectionSeekBar) viewFindViewById7;
        View viewFindViewById8 = view.findViewById(R$id.tv_template_text_color_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.colorTitleView = (TextView) viewFindViewById8;
        View viewFindViewById9 = view.findViewById(R$id.color_picker_text);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.textColorPicker = (ColorPickerView) viewFindViewById9;
        this.fontAdapter = new OptionPickerAdapter<>(new Function1() { // from class: com.oplus.aiunit.vision.m8n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TextTabFragment.P2((ViewGroup) obj);
            }
        }, new Function3() { // from class: com.oplus.aiunit.vision.n8n
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return TextTabFragment.S2((View) obj, (FontChoice) obj2, ((Boolean) obj3).booleanValue());
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.o8n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TextTabFragment.T2((FontChoice) obj);
            }
        }, new Function1() { // from class: com.oplus.aiunit.vision.p8n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TextTabFragment.U2(this.i, (FontChoice) obj);
            }
        });
        RecyclerView recyclerView = this.fontRecyclerView;
        COUISectionSeekBar cOUISectionSeekBar = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fontRecyclerView");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext(), 0, false));
        RecyclerView recyclerView2 = this.fontRecyclerView;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fontRecyclerView");
            recyclerView2 = null;
        }
        OptionPickerAdapter<FontChoice> optionPickerAdapter = this.fontAdapter;
        if (optionPickerAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fontAdapter");
            optionPickerAdapter = null;
        }
        recyclerView2.setAdapter(optionPickerAdapter);
        RecyclerView recyclerView3 = this.fontRecyclerView;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fontRecyclerView");
            recyclerView3 = null;
        }
        recyclerView3.setOverScrollMode(2);
        COUIScrollView cOUIScrollView = this.rootScrollView;
        if (cOUIScrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootScrollView");
            cOUIScrollView = null;
        }
        cOUIScrollView.setOverScrollMode(2);
        C1();
        B2();
        COUISectionSeekBar cOUISectionSeekBar2 = this.weightSeekBar;
        if (cOUISectionSeekBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("weightSeekBar");
            cOUISectionSeekBar2 = null;
        }
        cOUISectionSeekBar2.setMax(8);
        COUISectionSeekBar cOUISectionSeekBar3 = this.weightSeekBar;
        if (cOUISectionSeekBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("weightSeekBar");
        } else {
            cOUISectionSeekBar = cOUISectionSeekBar3;
        }
        cOUISectionSeekBar.setOnSeekBarChangeListener(new d());
        this.currentPalette = G0();
        N2();
        O2();
    }

    public final String q3(TemplateUiState state) {
        StringBuilder sb = new StringBuilder();
        sb.append(state.getTemplateId());
        sb.append('|');
        sb.append(state.getDataSourceCategoryId());
        sb.append('|');
        String textColorStyleCurrent = state.getTextColorStyleCurrent();
        if (textColorStyleCurrent == null) {
            textColorStyleCurrent = "";
        }
        sb.append(textColorStyleCurrent);
        sb.append('|');
        for (TemplateTextState templateTextState : state.o()) {
            sb.append(templateTextState.getSlotId());
            sb.append(AbstractJsonLexerKt.COLON);
            sb.append(templateTextState.getDataSourceId());
            sb.append(AbstractJsonLexerKt.COLON);
            sb.append(templateTextState.getRelatedId());
            sb.append(';');
        }
        for (TemplateImageItem templateImageItem : state.getImage().b()) {
            sb.append("im:");
            String relatedId = templateImageItem.getRelatedId();
            if (relatedId == null) {
                relatedId = "";
            }
            sb.append(relatedId);
            sb.append(AbstractJsonLexerKt.COLON);
            String dataSourceId = templateImageItem.getDataSourceId();
            if (dataSourceId == null) {
                dataSourceId = "";
            }
            sb.append(dataSourceId);
            sb.append(AbstractJsonLexerKt.COLON);
            sb.append(templateImageItem.getBgColor());
            sb.append(';');
        }
        return sb.toString();
    }

    public final Set<String> t2() {
        TemplateConfig config;
        DataSource dataSource;
        Set<String> set;
        Object next;
        List<DataSourceOption> options;
        qnm qnmVarC1 = p0().c1();
        if (qnmVarC1 == null || (config = qnmVarC1.getConfig()) == null || (dataSource = config.getDataSource()) == null) {
            return SetsKt.emptySet();
        }
        String dataSourceCategoryId = p0().g1().getValue().getDataSourceCategoryId();
        Iterator<T> it = dataSource.getOptions().iterator();
        while (true) {
            set = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.areEqual(((DataSourceCategory) next).getCategoryId(), dataSourceCategoryId)) {
                break;
            }
        }
        DataSourceCategory dataSourceCategory = (DataSourceCategory) next;
        if (dataSourceCategory == null) {
            dataSourceCategory = (DataSourceCategory) CollectionsKt.firstOrNull((List) dataSource.getOptions());
        }
        if (dataSourceCategory != null && (options = dataSourceCategory.getOptions()) != null) {
            List<DataSourceOption> list = options;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(((DataSourceOption) it2.next()).getId());
            }
            set = CollectionsKt.toSet(arrayList);
        }
        return set == null ? SetsKt.emptySet() : set;
    }

    public final void w2() {
        List<TextSlot> listN3 = n3();
        if (listN3.isEmpty()) {
            return;
        }
        List<TextSlot> list = listN3;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((TextSlot) it.next()).getSlotId());
        }
        String selectedTextSlotId = p0().g1().getValue().getSelectedTextSlotId();
        if (selectedTextSlotId == null || !arrayList.contains(selectedTextSlotId)) {
            nva nvaVar = nva.a;
            p0().Z1((String) CollectionsKt.first(nvaVar.d(nvaVar.e(p0().c1()), arrayList)));
        }
    }

    public final int x2(int weight) {
        return RangesKt.coerceIn((RangesKt.coerceIn(weight, 100, 900) - 100) / 100, 0, 8);
    }

    public final void z2() {
        View view;
        LinearLayout linearLayout = this.slotContainer;
        if (linearLayout != null) {
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("slotContainer");
                linearLayout = null;
            }
            view = linearLayout.findFocus();
        } else {
            view = null;
        }
        if (view == null && (view = getView()) == null) {
            FragmentActivity activity = getActivity();
            View currentFocus = activity != null ? activity.getCurrentFocus() : null;
            if (currentFocus == null) {
                return;
            } else {
                view = currentFocus;
            }
        }
        fla.a(view);
    }
}

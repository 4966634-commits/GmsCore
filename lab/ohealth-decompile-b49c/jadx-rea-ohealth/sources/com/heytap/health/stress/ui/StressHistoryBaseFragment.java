package com.heytap.health.stress.ui;

import android.text.format.DateFormat;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.core.view.KeyEventDispatcher;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.panel.COUIBottomSheetDialogFragment;
import com.coui.appcompat.panel.COUIPanelFragment;
import com.github.mikephil.charting.data.Entry;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengine.model.stress.StressDataStat;
import com.heytap.health.base.base.BaseFragment;
import com.heytap.health.base.livedata.OLiveData;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.health.base.view.CommonScrollTopLineView;
import com.heytap.health.health.family.FamilyMoreDataDetailConfigBean;
import com.heytap.health.health.storemodel.DataModel;
import com.heytap.health.stress.R$id;
import com.heytap.health.stress.R$layout;
import com.heytap.health.stress.R$string;
import com.heytap.health.stress.bean.StressBean;
import com.heytap.health.stress.ui.StressHistoryBaseFragment;
import com.heytap.health.stress.util.ChartType;
import com.heytap.health.stress.view.StressCandleChart;
import com.heytap.health.stress.view.StressDetailView;
import com.heytap.health.stress.view.StressPercentPieView;
import com.heytap.health.stress.viewmodel.StressHistoryViewModel;
import com.heytap.health.stress.viewmodel.StressStoreViewModel;
import com.oplus.aiunit.vision.bpl;
import com.oplus.aiunit.vision.eil;
import com.oplus.aiunit.vision.ex9;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.h55;
import com.oplus.aiunit.vision.pqc;
import com.oplus.aiunit.vision.rlo;
import com.oplus.aiunit.vision.rnl;
import com.oplus.aiunit.vision.xfl;
import com.oplus.aiunit.vision.yfl;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0019\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u0004H\u0004¢\u0006\u0004\b \u0010\u0003J\u000f\u0010!\u001a\u00020\u0004H$¢\u0006\u0004\b!\u0010\u0003J\u0017\u0010$\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"H\u0004¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020\u0004¢\u0006\u0004\b&\u0010\u0003J\r\u0010'\u001a\u00020\u0004¢\u0006\u0004\b'\u0010\u0003JI\u00102\u001a\u00020\u00042\u000e\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0(2\u0006\u0010+\u001a\u00020\u00182\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,2\u0006\u0010/\u001a\u00020,2\b\u00101\u001a\u0004\u0018\u000100H\u0004¢\u0006\u0004\b2\u00103J3\u00106\u001a\u00020\u00042\u0012\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000205040(2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,H\u0004¢\u0006\u0004\b6\u00107J-\u00108\u001a\u00020\u00042\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000e0(2\u0006\u0010-\u001a\u00020,2\u0006\u0010.\u001a\u00020,H\u0004¢\u0006\u0004\b8\u00107J\u000f\u00109\u001a\u00020\u0004H$¢\u0006\u0004\b9\u0010\u0003J\u0019\u0010;\u001a\u00020\u00042\b\u0010:\u001a\u0004\u0018\u00010)H$¢\u0006\u0004\b;\u0010<J\u001f\u0010>\u001a\u00020\u00042\u000e\u0010=\u001a\n\u0012\u0004\u0012\u000205\u0018\u000104H$¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\u0004H&¢\u0006\u0004\b@\u0010\u0003J\u000f\u0010A\u001a\u00020\u0004H&¢\u0006\u0004\bA\u0010\u0003J\u0017\u0010B\u001a\u00020\u00042\u0006\u0010.\u001a\u00020,H\u0004¢\u0006\u0004\bB\u0010CJ\u0017\u0010E\u001a\u00020,2\u0006\u0010D\u001a\u00020,H\u0004¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020,2\u0006\u0010D\u001a\u00020,H\u0004¢\u0006\u0004\bG\u0010FJ\u0017\u0010H\u001a\u00020,2\u0006\u0010D\u001a\u00020,H\u0004¢\u0006\u0004\bH\u0010FJ\u0017\u0010I\u001a\u00020,2\u0006\u0010D\u001a\u00020,H\u0004¢\u0006\u0004\bI\u0010FJ\u0017\u0010J\u001a\u00020,2\u0006\u0010D\u001a\u00020,H\u0004¢\u0006\u0004\bJ\u0010FJ\u0017\u0010K\u001a\u00020,2\u0006\u0010D\u001a\u00020,H\u0004¢\u0006\u0004\bK\u0010FJ\u0017\u0010N\u001a\u00020,2\u0006\u0010M\u001a\u00020LH\u0004¢\u0006\u0004\bN\u0010OJ\u0015\u0010P\u001a\u00020L2\u0006\u0010D\u001a\u00020,¢\u0006\u0004\bP\u0010QJ\u001f\u0010S\u001a\u00020\u00042\u0006\u0010R\u001a\u00020\u00122\u0006\u0010D\u001a\u00020,H\u0004¢\u0006\u0004\bS\u0010TJ\u0017\u0010W\u001a\u00020\u00042\u0006\u0010V\u001a\u00020UH&¢\u0006\u0004\bW\u0010XJ\r\u0010Y\u001a\u00020\u0004¢\u0006\u0004\bY\u0010\u0003R\u001a\u0010^\u001a\u00020\u00128\u0006X\u0086D¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]R\u001a\u0010b\u001a\u00020\u00188\u0006X\u0086D¢\u0006\f\n\u0004\b_\u0010`\u001a\u0004\ba\u0010\u001aR\u001a\u0010g\u001a\u00020,8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR$\u0010o\u001a\u0004\u0018\u00010h8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010j\u001a\u0004\bk\u0010l\"\u0004\bm\u0010nR*\u0010v\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bp\u0010q\u001a\u0004\br\u0010s\"\u0004\bt\u0010uR.\u0010z\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000205040(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bw\u0010q\u001a\u0004\bx\u0010s\"\u0004\by\u0010uR(\u0010~\u001a\b\u0012\u0004\u0012\u00020\u000e0(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b{\u0010q\u001a\u0004\b|\u0010s\"\u0004\b}\u0010uR/\u0010\u0086\u0001\u001a\t\u0012\u0005\u0012\u00030\u0080\u00010\u007f8\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0005\b\u0085\u0001\u0010?R*\u0010\u008e\u0001\u001a\u00030\u0087\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0006\b\u008c\u0001\u0010\u008d\u0001R*\u0010\u0096\u0001\u001a\u00030\u008f\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u0090\u0001\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001R*\u0010\u009e\u0001\u001a\u00030\u0097\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001\"\u0006\b\u009c\u0001\u0010\u009d\u0001R*\u0010¦\u0001\u001a\u00030\u009f\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b \u0001\u0010¡\u0001\u001a\u0006\b¢\u0001\u0010£\u0001\"\u0006\b¤\u0001\u0010¥\u0001R*\u0010ª\u0001\u001a\u00030\u009f\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b§\u0001\u0010¡\u0001\u001a\u0006\b¨\u0001\u0010£\u0001\"\u0006\b©\u0001\u0010¥\u0001R*\u0010®\u0001\u001a\u00030\u009f\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b«\u0001\u0010¡\u0001\u001a\u0006\b¬\u0001\u0010£\u0001\"\u0006\b\u00ad\u0001\u0010¥\u0001R*\u0010²\u0001\u001a\u00030\u009f\u00018\u0006@\u0006X\u0086.¢\u0006\u0018\n\u0006\b¯\u0001\u0010¡\u0001\u001a\u0006\b°\u0001\u0010£\u0001\"\u0006\b±\u0001\u0010¥\u0001R\u001a\u0010¶\u0001\u001a\u00030³\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R\u001a\u0010¸\u0001\u001a\u00030³\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b·\u0001\u0010µ\u0001R\u001a\u0010¼\u0001\u001a\u00030¹\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\u001a\u0010¾\u0001\u001a\u00030³\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b½\u0001\u0010µ\u0001R\u001a\u0010Â\u0001\u001a\u00030¿\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001R\u001a\u0010Æ\u0001\u001a\u00030Ã\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÄ\u0001\u0010Å\u0001R%\u0010É\u0001\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0014\n\u0004\b`\u0010d\u001a\u0005\bÇ\u0001\u0010f\"\u0005\bÈ\u0001\u0010CR&\u0010Í\u0001\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÊ\u0001\u0010d\u001a\u0005\bË\u0001\u0010f\"\u0005\bÌ\u0001\u0010CR&\u0010Ñ\u0001\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÎ\u0001\u0010d\u001a\u0005\bÏ\u0001\u0010f\"\u0005\bÐ\u0001\u0010CR&\u0010Õ\u0001\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÒ\u0001\u0010d\u001a\u0005\bÓ\u0001\u0010f\"\u0005\bÔ\u0001\u0010CR&\u0010Ù\u0001\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÖ\u0001\u0010d\u001a\u0005\b×\u0001\u0010f\"\u0005\bØ\u0001\u0010CR&\u0010Ý\u0001\u001a\u00020,8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bÚ\u0001\u0010d\u001a\u0005\bÛ\u0001\u0010f\"\u0005\bÜ\u0001\u0010CR,\u0010å\u0001\u001a\u0005\u0018\u00010Þ\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bß\u0001\u0010à\u0001\u001a\u0006\bá\u0001\u0010â\u0001\"\u0006\bã\u0001\u0010ä\u0001R*\u0010é\u0001\u001a\u00030æ\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\bç\u0001\u0010è\u0001\u001a\u0006\bé\u0001\u0010ê\u0001\"\u0006\bë\u0001\u0010ì\u0001R \u0010ï\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010)0í\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bè\u0001\u0010î\u0001R&\u0010ñ\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0004\u0012\u000205\u0018\u0001040í\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bð\u0001\u0010î\u0001R\u001e\u0010ó\u0001\u001a\t\u0012\u0004\u0012\u00020\u000e0í\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bò\u0001\u0010î\u0001R\u001b\u0010ö\u0001\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bô\u0001\u0010õ\u0001R,\u0010þ\u0001\u001a\u0005\u0018\u00010÷\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bø\u0001\u0010ù\u0001\u001a\u0006\bú\u0001\u0010û\u0001\"\u0006\bü\u0001\u0010ý\u0001R\u0015\u0010\u0080\u0002\u001a\u00030æ\u00018F¢\u0006\b\u001a\u0006\bÿ\u0001\u0010ê\u0001R\u0019\u0010\u0083\u0002\u001a\u0004\u0018\u00010U8$X¤\u0004¢\u0006\b\u001a\u0006\b\u0081\u0002\u0010\u0082\u0002R\u0018\u00101\u001a\u0004\u0018\u0001008$X¤\u0004¢\u0006\b\u001a\u0006\b\u0084\u0002\u0010\u0085\u0002¨\u0006\u0086\u0002"}, d2 = {"Lcom/heytap/health/stress/ui/StressHistoryBaseFragment;", "Lcom/heytap/health/base/base/BaseFragment;", "<init>", "()V", "", "A1", "Y1", "B1", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "dialogFragment", "Lcom/coui/appcompat/panel/COUIPanelFragment;", "G0", "(Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;)Lcom/coui/appcompat/panel/COUIPanelFragment;", "j3", "", "balance", "n3", "(F)V", "", "showText", "G2", "(Ljava/lang/String;)V", "H2", "E2", "", "h0", "()I", "Landroid/view/View;", "view", "initView", "(Landroid/view/View;)V", "initData", "h3", "m3", "", "xValue", "t2", "(D)V", "A0", "J2", "Lcom/heytap/health/base/livedata/OLiveData;", "Lcom/heytap/health/stress/bean/StressBean;", "liveData", "groupUnitType", "", "startTime", "endTime", "defaultStartTime", "Lcom/heytap/health/stress/util/ChartType;", "chartType", "F0", "(Lcom/heytap/health/base/livedata/OLiveData;IJJJLcom/heytap/health/stress/util/ChartType;)V", "", "Lcom/heytap/databaseengine/model/stress/StressDataStat;", "B0", "(Lcom/heytap/health/base/livedata/OLiveData;JJ)V", "D0", "v1", "stressBean", "s3", "(Lcom/heytap/health/stress/bean/StressBean;)V", "statList", "q3", "(Ljava/util/List;)V", "z2", "x2", "t3", "(J)V", "timestamp", "Q0", "(J)J", "R0", "P0", "M0", "S0", "T0", "Ljava/time/LocalDateTime;", "localDateTime", "h2", "(Ljava/time/LocalDateTime;)J", "s2", "(J)Ljava/time/LocalDateTime;", "tag", "l3", "(Ljava/lang/String;J)V", "Ljava/time/LocalDate;", "date", "B2", "(Ljava/time/LocalDate;)V", "u3", "n", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "o", "I", "j1", "MONTH_VALUE", TtmlNode.TAG_P, "J", "u1", "()J", "WEEK_TIME", "Lcom/heytap/health/stress/viewmodel/StressHistoryViewModel;", "q", "Lcom/heytap/health/stress/viewmodel/StressHistoryViewModel;", "getMViewModel", "()Lcom/heytap/health/stress/viewmodel/StressHistoryViewModel;", "setMViewModel", "(Lcom/heytap/health/stress/viewmodel/StressHistoryViewModel;)V", "mViewModel", "r", "Lcom/heytap/health/base/livedata/OLiveData;", "Z0", "()Lcom/heytap/health/base/livedata/OLiveData;", "setMDataStatLiveData", "(Lcom/heytap/health/base/livedata/OLiveData;)V", "mDataStatLiveData", CmcdData.STREAMING_FORMAT_SS, "k1", "setMOtherChartLiveData", "mOtherChartLiveData", "t", "V0", "setMBalanceLiveData", "mBalanceLiveData", "", "Lcom/oplus/aiunit/vision/eil;", "u", "Ljava/util/List;", "X0", "()Ljava/util/List;", "setMDataList", "mDataList", "Lcom/heytap/health/stress/view/StressCandleChart;", "v", "Lcom/heytap/health/stress/view/StressCandleChart;", "W0", "()Lcom/heytap/health/stress/view/StressCandleChart;", "K2", "(Lcom/heytap/health/stress/view/StressCandleChart;)V", "mChart", "Lcom/heytap/health/stress/view/StressDetailView;", "w", "Lcom/heytap/health/stress/view/StressDetailView;", "c1", "()Lcom/heytap/health/stress/view/StressDetailView;", "N2", "(Lcom/heytap/health/stress/view/StressDetailView;)V", "mDetailView", "Lcom/heytap/health/stress/view/StressPercentPieView;", "x", "Lcom/heytap/health/stress/view/StressPercentPieView;", "n1", "()Lcom/heytap/health/stress/view/StressPercentPieView;", "T2", "(Lcom/heytap/health/stress/view/StressPercentPieView;)V", "mPercentView", "Landroid/widget/TextView;", "y", "Landroid/widget/TextView;", "t1", "()Landroid/widget/TextView;", "c3", "(Landroid/widget/TextView;)V", "mTvStressRangeText", "z", "s1", "b3", "mTvStressRange", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "r1", "a3", "mTvStressNoData", "B", "q1", "Y2", "mTvStressDate", "Landroid/widget/ImageView;", "C", "Landroid/widget/ImageView;", "mIvPrevious", "D", "mIvNext", "Landroid/widget/LinearLayout;", ExifInterface.LONGITUDE_EAST, "Landroid/widget/LinearLayout;", "mLoading", UserInfo.SEX_FEMALE, "mIvStressIcon", "Landroid/widget/ScrollView;", "G", "Landroid/widget/ScrollView;", "mScrollView", "Lcom/heytap/health/base/view/CommonScrollTopLineView;", "H", "Lcom/heytap/health/base/view/CommonScrollTopLineView;", "mTopLine", "a1", "L2", "mDefaultEndTime", "L", "b1", "M2", "mDefaultStartTime", "M", "o1", "U2", "mStartTime", "Q", "e1", "O2", "mEndTime", "R", "i1", "S2", "mLastStartTime", ExifInterface.LONGITUDE_WEST, "f1", "P2", "mLastEndTime", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "X", "Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "U0", "()Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;", "setFamilyDetailConfig", "(Lcom/heytap/health/health/family/FamilyMoreDataDetailConfigBean;)V", "familyDetailConfig", "", "Y", "Z", "isNoData", "()Z", "d3", "(Z)V", "Landroidx/lifecycle/Observer;", "Landroidx/lifecycle/Observer;", "mDataStatObserver", "d0", "mOtherChartDataObserver", "e0", "mBalanceObserver", "f0", "Lcom/coui/appcompat/panel/COUIBottomSheetDialogFragment;", "calendarDialogFragment", "Lcom/github/mikephil/charting/data/Entry;", "g0", "Lcom/github/mikephil/charting/data/Entry;", "getSelectEntry", "()Lcom/github/mikephil/charting/data/Entry;", "g3", "(Lcom/github/mikephil/charting/data/Entry;)V", "selectEntry", "Z1", "isFromFamily", "I0", "()Ljava/time/LocalDate;", "chartCurrentStartTime", "L0", "()Lcom/heytap/health/stress/util/ChartType;", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nStressHistoryBaseFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StressHistoryBaseFragment.kt\ncom/heytap/health/stress/ui/StressHistoryBaseFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,489:1\n1869#2,2:490\n*S KotlinDebug\n*F\n+ 1 StressHistoryBaseFragment.kt\ncom/heytap/health/stress/ui/StressHistoryBaseFragment\n*L\n447#1:490,2\n*E\n"})
/* loaded from: classes11.dex */
public abstract class StressHistoryBaseFragment extends BaseFragment {

    /* renamed from: A, reason: from kotlin metadata */
    public TextView mTvStressNoData;

    /* renamed from: B, reason: from kotlin metadata */
    public TextView mTvStressDate;

    /* renamed from: C, reason: from kotlin metadata */
    public ImageView mIvPrevious;

    /* renamed from: D, reason: from kotlin metadata */
    public ImageView mIvNext;

    /* renamed from: E, reason: from kotlin metadata */
    public LinearLayout mLoading;

    /* renamed from: F, reason: from kotlin metadata */
    public ImageView mIvStressIcon;

    /* renamed from: G, reason: from kotlin metadata */
    public ScrollView mScrollView;

    /* renamed from: H, reason: from kotlin metadata */
    public CommonScrollTopLineView mTopLine;

    /* renamed from: I, reason: from kotlin metadata */
    public long mDefaultEndTime;

    /* renamed from: L, reason: from kotlin metadata */
    public long mDefaultStartTime;

    /* renamed from: M, reason: from kotlin metadata */
    public long mStartTime;

    /* renamed from: Q, reason: from kotlin metadata */
    public long mEndTime;

    /* renamed from: R, reason: from kotlin metadata */
    public long mLastStartTime;

    /* renamed from: W, reason: from kotlin metadata */
    public long mLastEndTime;

    /* renamed from: X, reason: from kotlin metadata */
    @Nullable
    public FamilyMoreDataDetailConfigBean familyDetailConfig;

    /* renamed from: f0, reason: from kotlin metadata */
    @Nullable
    public COUIBottomSheetDialogFragment calendarDialogFragment;

    /* renamed from: g0, reason: from kotlin metadata */
    @Nullable
    public Entry selectEntry;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public StressHistoryViewModel mViewModel;

    /* renamed from: v, reason: from kotlin metadata */
    public StressCandleChart mChart;

    /* renamed from: w, reason: from kotlin metadata */
    public StressDetailView mDetailView;

    /* renamed from: x, reason: from kotlin metadata */
    public StressPercentPieView mPercentView;

    /* renamed from: y, reason: from kotlin metadata */
    public TextView mTvStressRangeText;

    /* renamed from: z, reason: from kotlin metadata */
    public TextView mTvStressRange;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final String TAG = "StressHistoryBaseFragment";

    /* renamed from: o, reason: from kotlin metadata */
    public final int MONTH_VALUE = 31;

    /* renamed from: p, reason: from kotlin metadata */
    public final long WEEK_TIME = 604799999;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public OLiveData<StressBean> mDataStatLiveData = new OLiveData<>();

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public OLiveData<List<StressDataStat>> mOtherChartLiveData = new OLiveData<>();

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public OLiveData<Float> mBalanceLiveData = new OLiveData<>();

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public List<eil> mDataList = new ArrayList();

    /* renamed from: Y, reason: from kotlin metadata */
    public boolean isNoData = true;

    /* renamed from: Z, reason: from kotlin metadata */
    @NotNull
    public final Observer<StressBean> mDataStatObserver = new Observer() { // from class: com.oplus.aiunit.vision.gml
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            StressHistoryBaseFragment.n2(this.i, (StressBean) obj);
        }
    };

    /* renamed from: d0, reason: from kotlin metadata */
    @NotNull
    public final Observer<List<StressDataStat>> mOtherChartDataObserver = new Observer() { // from class: com.oplus.aiunit.vision.hml
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            StressHistoryBaseFragment.p2(this.i, (List) obj);
        }
    };

    /* renamed from: e0, reason: from kotlin metadata */
    @NotNull
    public final Observer<Float> mBalanceObserver = new Observer() { // from class: com.oplus.aiunit.vision.wll
        @Override // androidx.lifecycle.Observer
        public final void onChanged(Object obj) {
            StressHistoryBaseFragment.m2(this.i, ((Float) obj).floatValue());
        }
    };

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChartType.values().length];
            try {
                iArr[ChartType.WEEK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChartType.MONTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChartType.YEAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/heytap/health/stress/ui/StressHistoryBaseFragment$b", "Lcom/oplus/aiunit/vision/xfl;", "Lcom/oplus/aiunit/vision/yfl;", "resultBean", "", "b", "(Lcom/oplus/aiunit/vision/yfl;)V", "stress_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class b extends xfl {

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[ChartType.values().length];
                try {
                    iArr[ChartType.WEEK.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ChartType.MONTH.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ChartType.YEAR.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public b() {
            super(StressHistoryBaseFragment.this);
        }

        @Override // com.oplus.aiunit.vision.ye1
        public void b(yfl resultBean) {
            long jA;
            long jH2;
            Intrinsics.checkNotNullParameter(resultBean, "resultBean");
            LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(resultBean.a()), ZoneId.systemDefault());
            if (StressHistoryBaseFragment.this.Z1()) {
                FamilyMoreDataDetailConfigBean familyDetailConfig = StressHistoryBaseFragment.this.getFamilyDetailConfig();
                Intrinsics.checkNotNull(familyDetailConfig);
                jA = familyDetailConfig.getDayTime();
            } else if (resultBean.b() instanceof StressDataStat) {
                Object objB = resultBean.b();
                Intrinsics.checkNotNull(objB, "null cannot be cast to non-null type com.heytap.databaseengine.model.stress.StressDataStat");
                jA = h55.a(((StressDataStat) objB).getDate());
            } else {
                jA = LocalDate.now().plusDays(1L).atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1000;
            }
            f2b.o(StressHistoryBaseFragment.this.getTAG(), "initLastDataTime() defaultTime: " + jA);
            ChartType chartTypeL0 = StressHistoryBaseFragment.this.L0();
            int i = chartTypeL0 == null ? -1 : a.$EnumSwitchMapping$0[chartTypeL0.ordinal()];
            if (i == 1) {
                StressHistoryBaseFragment stressHistoryBaseFragment = StressHistoryBaseFragment.this;
                Intrinsics.checkNotNull(localDateTimeOfInstant);
                stressHistoryBaseFragment.U2(stressHistoryBaseFragment.h2(localDateTimeOfInstant));
                StressHistoryBaseFragment stressHistoryBaseFragment2 = StressHistoryBaseFragment.this;
                stressHistoryBaseFragment2.O2(stressHistoryBaseFragment2.Q0(System.currentTimeMillis()));
                StressHistoryBaseFragment stressHistoryBaseFragment3 = StressHistoryBaseFragment.this;
                stressHistoryBaseFragment3.L2(stressHistoryBaseFragment3.Q0(jA));
                StressHistoryBaseFragment stressHistoryBaseFragment4 = StressHistoryBaseFragment.this;
                stressHistoryBaseFragment4.M2(stressHistoryBaseFragment4.R0(jA));
            } else if (i == 2) {
                StressHistoryBaseFragment stressHistoryBaseFragment5 = StressHistoryBaseFragment.this;
                Intrinsics.checkNotNull(localDateTimeOfInstant);
                stressHistoryBaseFragment5.U2(stressHistoryBaseFragment5.P0(stressHistoryBaseFragment5.h2(localDateTimeOfInstant)));
                int iLengthOfMonth = LocalDate.now().lengthOfMonth();
                StressHistoryBaseFragment stressHistoryBaseFragment6 = StressHistoryBaseFragment.this;
                if (iLengthOfMonth < stressHistoryBaseFragment6.getMONTH_VALUE()) {
                    LocalDate localDatePlusDays = LocalDate.now().with(TemporalAdjusters.lastDayOfMonth()).plusDays(StressHistoryBaseFragment.this.getMONTH_VALUE() - iLengthOfMonth);
                    StressHistoryBaseFragment stressHistoryBaseFragment7 = StressHistoryBaseFragment.this;
                    LocalDateTime localDateTimeAtStartOfDay = localDatePlusDays.atStartOfDay();
                    Intrinsics.checkNotNullExpressionValue(localDateTimeAtStartOfDay, "atStartOfDay(...)");
                    jH2 = stressHistoryBaseFragment7.h2(localDateTimeAtStartOfDay);
                } else {
                    StressHistoryBaseFragment stressHistoryBaseFragment8 = StressHistoryBaseFragment.this;
                    LocalDateTime localDateTimeAtStartOfDay2 = LocalDate.now().with(TemporalAdjusters.lastDayOfMonth()).atStartOfDay();
                    Intrinsics.checkNotNullExpressionValue(localDateTimeAtStartOfDay2, "atStartOfDay(...)");
                    jH2 = stressHistoryBaseFragment8.h2(localDateTimeAtStartOfDay2);
                }
                stressHistoryBaseFragment6.O2(jH2);
                StressHistoryBaseFragment stressHistoryBaseFragment9 = StressHistoryBaseFragment.this;
                stressHistoryBaseFragment9.L2(stressHistoryBaseFragment9.M0(jA));
                StressHistoryBaseFragment stressHistoryBaseFragment10 = StressHistoryBaseFragment.this;
                stressHistoryBaseFragment10.M2(stressHistoryBaseFragment10.P0(jA));
            } else if (i == 3) {
                StressHistoryBaseFragment stressHistoryBaseFragment11 = StressHistoryBaseFragment.this;
                Intrinsics.checkNotNull(localDateTimeOfInstant);
                stressHistoryBaseFragment11.U2(stressHistoryBaseFragment11.T0(stressHistoryBaseFragment11.h2(localDateTimeOfInstant)));
                StressHistoryBaseFragment stressHistoryBaseFragment12 = StressHistoryBaseFragment.this;
                LocalDateTime localDateTimeAtStartOfDay3 = LocalDate.now().with(TemporalAdjusters.lastDayOfYear()).atStartOfDay();
                Intrinsics.checkNotNullExpressionValue(localDateTimeAtStartOfDay3, "atStartOfDay(...)");
                stressHistoryBaseFragment12.O2(stressHistoryBaseFragment12.h2(localDateTimeAtStartOfDay3));
                StressHistoryBaseFragment stressHistoryBaseFragment13 = StressHistoryBaseFragment.this;
                stressHistoryBaseFragment13.L2(stressHistoryBaseFragment13.S0(jA));
                StressHistoryBaseFragment stressHistoryBaseFragment14 = StressHistoryBaseFragment.this;
                stressHistoryBaseFragment14.M2(stressHistoryBaseFragment14.T0(jA));
            }
            StressHistoryBaseFragment stressHistoryBaseFragment15 = StressHistoryBaseFragment.this;
            stressHistoryBaseFragment15.l3("mDefaultStartTime", stressHistoryBaseFragment15.getMDefaultStartTime());
            StressHistoryBaseFragment.this.m3();
        }
    }

    private final void A1() {
        if (getArguments() != null) {
            this.familyDetailConfig = (FamilyMoreDataDetailConfigBean) requireArguments().getSerializable("ARGUMENT_MORE_DATA_DETAIL");
        }
    }

    private final void B1() {
        StressStoreViewModel stressStoreViewModel = (StressStoreViewModel) new ViewModelProvider(this).get(StressStoreViewModel.class);
        FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean = this.familyDetailConfig;
        if (familyMoreDataDetailConfigBean != null) {
            Intrinsics.checkNotNull(familyMoreDataDetailConfigBean);
            stressStoreViewModel.y(familyMoreDataDetailConfigBean.getSsoid());
        }
        new b().k(DataModel.LAST).e(stressStoreViewModel);
    }

    public static final void C1(StressHistoryBaseFragment stressHistoryBaseFragment, View view) {
        stressHistoryBaseFragment.j3();
    }

    private final COUIPanelFragment G0(final COUIBottomSheetDialogFragment dialogFragment) {
        LocalDate localDateI0 = I0();
        Intrinsics.checkNotNull(localDateI0);
        FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean = this.familyDetailConfig;
        return new StressCalendarFragment(familyMoreDataDetailConfigBean != null ? familyMoreDataDetailConfigBean.getSsoid() : null, localDateI0, new Function1() { // from class: com.oplus.aiunit.vision.yll
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StressHistoryBaseFragment.H0(this.i, dialogFragment, (LocalDate) obj);
            }
        });
    }

    public static final Unit H0(StressHistoryBaseFragment stressHistoryBaseFragment, COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment, LocalDate date) {
        Intrinsics.checkNotNullParameter(date, "date");
        stressHistoryBaseFragment.B2(date);
        if (cOUIBottomSheetDialogFragment != null) {
            cOUIBottomSheetDialogFragment.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static final void L1(StressHistoryBaseFragment stressHistoryBaseFragment, View view) {
        stressHistoryBaseFragment.j3();
    }

    public static final void N1(StressHistoryBaseFragment stressHistoryBaseFragment, View view) {
        stressHistoryBaseFragment.z2();
    }

    public static final void R1(StressHistoryBaseFragment stressHistoryBaseFragment, View view) {
        stressHistoryBaseFragment.x2();
    }

    public static final void S1(StressHistoryBaseFragment stressHistoryBaseFragment, String str) {
        stressHistoryBaseFragment.G2(str);
    }

    public static final void U1(StressHistoryBaseFragment stressHistoryBaseFragment, String str) {
        stressHistoryBaseFragment.H2(str);
    }

    public static final void X1(StressHistoryBaseFragment stressHistoryBaseFragment, String str) {
        stressHistoryBaseFragment.E2(str);
    }

    private final void Y1() {
        this.mViewModel = (StressHistoryViewModel) new ViewModelProvider(this).get(StressHistoryViewModel.class);
        if (Z1()) {
            StressHistoryViewModel stressHistoryViewModel = this.mViewModel;
            Intrinsics.checkNotNull(stressHistoryViewModel);
            FamilyMoreDataDetailConfigBean familyMoreDataDetailConfigBean = this.familyDetailConfig;
            Intrinsics.checkNotNull(familyMoreDataDetailConfigBean);
            stressHistoryViewModel.G(familyMoreDataDetailConfigBean.getSsoid());
        }
        this.mDataStatLiveData.observe(this, this.mDataStatObserver);
        this.mOtherChartLiveData.observe(this, this.mOtherChartDataObserver);
        this.mBalanceLiveData.observe(this, this.mBalanceObserver);
    }

    private final void j3() {
        FragmentManager supportFragmentManager;
        List<Fragment> fragments;
        FragmentActivity activity = getActivity();
        if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null || (fragments = supportFragmentManager.getFragments()) == null) {
            return;
        }
        Iterator<T> it = fragments.iterator();
        while (it.hasNext()) {
            if (((Fragment) it.next()) instanceof StressHistoryBaseFragment) {
                COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment = this.calendarDialogFragment;
                if (cOUIBottomSheetDialogFragment != null) {
                    cOUIBottomSheetDialogFragment.dismiss();
                }
                COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment2 = new COUIBottomSheetDialogFragment();
                this.calendarDialogFragment = cOUIBottomSheetDialogFragment2;
                cOUIBottomSheetDialogFragment2.setMainPanelFragment(G0(cOUIBottomSheetDialogFragment2));
                FragmentActivity activity2 = getActivity();
                if (activity2 != null) {
                    pqc.d().a("moduleid", 3).a("position1", 3).a("position2", -1).b();
                    COUIBottomSheetDialogFragment cOUIBottomSheetDialogFragment3 = this.calendarDialogFragment;
                    if (cOUIBottomSheetDialogFragment3 != null) {
                        cOUIBottomSheetDialogFragment3.show(activity2.getSupportFragmentManager(), "calendar Panel fragment");
                    }
                }
            }
        }
    }

    public static final void m2(StressHistoryBaseFragment stressHistoryBaseFragment, float f) {
        stressHistoryBaseFragment.n3(f);
    }

    public static final void n2(StressHistoryBaseFragment stressHistoryBaseFragment, StressBean stressBean) {
        stressHistoryBaseFragment.s3(stressBean);
    }

    public static final void p2(StressHistoryBaseFragment stressHistoryBaseFragment, List list) {
        stressHistoryBaseFragment.q3(list);
        stressHistoryBaseFragment.u3();
    }

    public static final void w2(StressHistoryBaseFragment stressHistoryBaseFragment, double d) {
        rnl.c(stressHistoryBaseFragment.TAG, "moveToDataXDelayed x = " + d);
        stressHistoryBaseFragment.W0().setVisibility(0);
        LinearLayout linearLayout = stressHistoryBaseFragment.mLoading;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoading");
            linearLayout = null;
        }
        linearLayout.setVisibility(8);
    }

    public static final void z1(StressHistoryBaseFragment stressHistoryBaseFragment) {
        stressHistoryBaseFragment.B1();
    }

    public final void A0() {
        ChartType chartTypeL0 = L0();
        int i = chartTypeL0 == null ? -1 : a.$EnumSwitchMapping$0[chartTypeL0.ordinal()];
        if (i == 1) {
            W0().animateWaveY(7);
        } else if (i == 2) {
            W0().animateWaveY(31);
        } else {
            if (i != 3) {
                return;
            }
            W0().animateWaveY(12);
        }
    }

    public final void B0(@NotNull OLiveData<List<StressDataStat>> liveData, long startTime, long endTime) {
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        StressHistoryViewModel stressHistoryViewModel = this.mViewModel;
        Intrinsics.checkNotNull(stressHistoryViewModel);
        stressHistoryViewModel.r(liveData, startTime, endTime);
    }

    public abstract void B2(@NotNull LocalDate date);

    public final void D0(@NotNull OLiveData<Float> liveData, long startTime, long endTime) {
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        StressHistoryViewModel stressHistoryViewModel = this.mViewModel;
        Intrinsics.checkNotNull(stressHistoryViewModel);
        stressHistoryViewModel.w(liveData, startTime, endTime, L0());
    }

    public final void E2(String showText) {
        if (requireActivity() instanceof ex9) {
            try {
                KeyEventDispatcher.Component componentRequireActivity = requireActivity();
                Intrinsics.checkNotNull(componentRequireActivity, "null cannot be cast to non-null type com.heytap.health.stress.util.IStressDialogListener");
                Float value = this.mBalanceLiveData.getValue();
                Intrinsics.checkNotNull(value);
                ((ex9) componentRequireActivity).t1(showText, value.floatValue());
            } catch (Exception unused) {
                KeyEventDispatcher.Component componentRequireActivity2 = requireActivity();
                Intrinsics.checkNotNull(componentRequireActivity2, "null cannot be cast to non-null type com.heytap.health.stress.util.IStressDialogListener");
                ((ex9) componentRequireActivity2).t1(showText, 0.0f);
            }
        }
    }

    public final void F0(@NotNull OLiveData<StressBean> liveData, int groupUnitType, long startTime, long endTime, long defaultStartTime, @Nullable ChartType chartType) {
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        StressHistoryViewModel stressHistoryViewModel = this.mViewModel;
        Intrinsics.checkNotNull(stressHistoryViewModel);
        stressHistoryViewModel.B(liveData, groupUnitType, startTime, endTime, defaultStartTime, chartType);
    }

    public final void G2(String showText) {
        if (requireActivity() instanceof ex9) {
            KeyEventDispatcher.Component componentRequireActivity = requireActivity();
            Intrinsics.checkNotNull(componentRequireActivity, "null cannot be cast to non-null type com.heytap.health.stress.util.IStressDialogListener");
            ((ex9) componentRequireActivity).a5(showText);
        }
    }

    public final void H2(String showText) {
        if (requireActivity() instanceof ex9) {
            KeyEventDispatcher.Component componentRequireActivity = requireActivity();
            Intrinsics.checkNotNull(componentRequireActivity, "null cannot be cast to non-null type com.heytap.health.stress.util.IStressDialogListener");
            ((ex9) componentRequireActivity).H5(showText);
        }
    }

    @Nullable
    public abstract LocalDate I0();

    public final void J2() {
        W0().reset();
    }

    public final void K2(@NotNull StressCandleChart stressCandleChart) {
        Intrinsics.checkNotNullParameter(stressCandleChart, "<set-?>");
        this.mChart = stressCandleChart;
    }

    @Nullable
    public abstract ChartType L0();

    public final void L2(long j) {
        this.mDefaultEndTime = j;
    }

    public final long M0(long timestamp) {
        LocalDateTime localDateTimeWith = s2(timestamp).with(TemporalAdjusters.firstDayOfNextMonth());
        Intrinsics.checkNotNullExpressionValue(localDateTimeWith, "with(...)");
        return h2(localDateTimeWith) - 1000;
    }

    public final void M2(long j) {
        this.mDefaultStartTime = j;
    }

    public final void N2(@NotNull StressDetailView stressDetailView) {
        Intrinsics.checkNotNullParameter(stressDetailView, "<set-?>");
        this.mDetailView = stressDetailView;
    }

    public final void O2(long j) {
        this.mEndTime = j;
    }

    public final long P0(long timestamp) {
        LocalDateTime localDateTimeWith = s2(timestamp).with(TemporalAdjusters.firstDayOfMonth());
        Intrinsics.checkNotNullExpressionValue(localDateTimeWith, "with(...)");
        return h2(localDateTimeWith);
    }

    public final void P2(long j) {
        this.mLastEndTime = j;
    }

    public final long Q0(long timestamp) {
        return s2(timestamp).plusDays(7 - r2.getDayOfWeek().getValue()).plusDays(1L).toLocalDate().atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli() - 1000;
    }

    public final long R0(long timestamp) {
        return s2(timestamp).plusDays(-(r0.getDayOfWeek().getValue() - 1)).toLocalDate().atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public final long S0(long timestamp) {
        LocalDateTime localDateTimeWith = s2(timestamp).with(TemporalAdjusters.firstDayOfNextYear());
        Intrinsics.checkNotNullExpressionValue(localDateTimeWith, "with(...)");
        return h2(localDateTimeWith) - 1000;
    }

    public final void S2(long j) {
        this.mLastStartTime = j;
    }

    public final long T0(long timestamp) {
        LocalDateTime localDateTimeWith = s2(timestamp).with(TemporalAdjusters.firstDayOfYear());
        Intrinsics.checkNotNullExpressionValue(localDateTimeWith, "with(...)");
        return h2(localDateTimeWith);
    }

    public final void T2(@NotNull StressPercentPieView stressPercentPieView) {
        Intrinsics.checkNotNullParameter(stressPercentPieView, "<set-?>");
        this.mPercentView = stressPercentPieView;
    }

    @Nullable
    /* renamed from: U0, reason: from getter */
    public final FamilyMoreDataDetailConfigBean getFamilyDetailConfig() {
        return this.familyDetailConfig;
    }

    public final void U2(long j) {
        this.mStartTime = j;
    }

    @NotNull
    public final OLiveData<Float> V0() {
        return this.mBalanceLiveData;
    }

    @NotNull
    public final StressCandleChart W0() {
        StressCandleChart stressCandleChart = this.mChart;
        if (stressCandleChart != null) {
            return stressCandleChart;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mChart");
        return null;
    }

    @NotNull
    public final List<eil> X0() {
        return this.mDataList;
    }

    public final void Y2(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.mTvStressDate = textView;
    }

    @NotNull
    public final OLiveData<StressBean> Z0() {
        return this.mDataStatLiveData;
    }

    public final boolean Z1() {
        return this.familyDetailConfig != null;
    }

    /* renamed from: a1, reason: from getter */
    public final long getMDefaultEndTime() {
        return this.mDefaultEndTime;
    }

    public final void a3(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.mTvStressNoData = textView;
    }

    /* renamed from: b1, reason: from getter */
    public final long getMDefaultStartTime() {
        return this.mDefaultStartTime;
    }

    public final void b3(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.mTvStressRange = textView;
    }

    @NotNull
    public final StressDetailView c1() {
        StressDetailView stressDetailView = this.mDetailView;
        if (stressDetailView != null) {
            return stressDetailView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mDetailView");
        return null;
    }

    public final void c3(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.mTvStressRangeText = textView;
    }

    public final void d3(boolean z) {
        this.isNoData = z;
    }

    /* renamed from: e1, reason: from getter */
    public final long getMEndTime() {
        return this.mEndTime;
    }

    /* renamed from: f1, reason: from getter */
    public final long getMLastEndTime() {
        return this.mLastEndTime;
    }

    public final void g3(@Nullable Entry entry) {
        this.selectEntry = entry;
    }

    @NotNull
    public final String getTAG() {
        return this.TAG;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    /* renamed from: h0 */
    public int getAndroidx.media3.extractor.text.ttml.TtmlNode.TAG_LAYOUT java.lang.String() {
        return R$layout.health_stress_fragment_history_base;
    }

    public final long h2(@NotNull LocalDateTime localDateTime) {
        Intrinsics.checkNotNullParameter(localDateTime, "localDateTime");
        return localDateTime.toLocalDate().atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }

    public final void h3() {
        n1().g();
        c1().l();
        r1().setText(R$string.health_stress_no_data);
        s1().setVisibility(4);
        s1().setText("");
        t1().setVisibility(0);
        r1().setVisibility(0);
    }

    /* renamed from: i1, reason: from getter */
    public final long getMLastStartTime() {
        return this.mLastStartTime;
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initData() {
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.fml
            @Override // java.lang.Runnable
            public final void run() {
                StressHistoryBaseFragment.z1(this.i);
            }
        }, 600L);
    }

    @Override // com.heytap.health.base.base.BaseFragment
    public void initView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        A1();
        Y1();
        View viewG0 = g0(R$id.iv_previous);
        Intrinsics.checkNotNullExpressionValue(viewG0, "findViewById(...)");
        this.mIvPrevious = (ImageView) viewG0;
        View viewG02 = g0(R$id.iv_next);
        Intrinsics.checkNotNullExpressionValue(viewG02, "findViewById(...)");
        this.mIvNext = (ImageView) viewG02;
        View viewG03 = g0(R$id.tv_date);
        Intrinsics.checkNotNullExpressionValue(viewG03, "findViewById(...)");
        Y2((TextView) viewG03);
        View viewG04 = g0(R$id.date_icon);
        Intrinsics.checkNotNullExpressionValue(viewG04, "findViewById(...)");
        this.mIvStressIcon = (ImageView) viewG04;
        View viewG05 = g0(R$id.chart_health_stress_history);
        Intrinsics.checkNotNullExpressionValue(viewG05, "findViewById(...)");
        K2((StressCandleChart) viewG05);
        View viewG06 = g0(R$id.loading_health_stress_history);
        Intrinsics.checkNotNullExpressionValue(viewG06, "findViewById(...)");
        this.mLoading = (LinearLayout) viewG06;
        View viewG07 = g0(R$id.health_stress_detail);
        Intrinsics.checkNotNullExpressionValue(viewG07, "findViewById(...)");
        N2((StressDetailView) viewG07);
        View viewG08 = g0(R$id.view_health_stress_percent);
        Intrinsics.checkNotNullExpressionValue(viewG08, "findViewById(...)");
        T2((StressPercentPieView) viewG08);
        View viewG09 = g0(R$id.health_stress_range_text);
        Intrinsics.checkNotNullExpressionValue(viewG09, "findViewById(...)");
        c3((TextView) viewG09);
        View viewG010 = g0(R$id.tv_health_stress_range);
        Intrinsics.checkNotNullExpressionValue(viewG010, "findViewById(...)");
        b3((TextView) viewG010);
        View viewG011 = g0(R$id.tv_health_stress_no_data);
        Intrinsics.checkNotNullExpressionValue(viewG011, "findViewById(...)");
        a3((TextView) viewG011);
        View viewG012 = g0(R$id.scrollview_stress);
        Intrinsics.checkNotNullExpressionValue(viewG012, "findViewById(...)");
        this.mScrollView = (ScrollView) viewG012;
        rlo.d(this, g0(R$id.stress_base_content_container));
        rlo.d(this, g0(R$id.fl_stress_date_container));
        rlo.e(this, g0(R$id.ll_range_container));
        rlo.e(this, g0(R$id.health_stress_view_explanation));
        q1().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.vll
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                StressHistoryBaseFragment.C1(this.i, view2);
            }
        });
        ImageView imageView = this.mIvStressIcon;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIvStressIcon");
            imageView = null;
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.zll
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                StressHistoryBaseFragment.L1(this.i, view2);
            }
        });
        ImageView imageView3 = this.mIvPrevious;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIvPrevious");
            imageView3 = null;
        }
        imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.aml
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                StressHistoryBaseFragment.N1(this.i, view2);
            }
        });
        ImageView imageView4 = this.mIvNext;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIvNext");
        } else {
            imageView2 = imageView4;
        }
        imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.bml
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                StressHistoryBaseFragment.R1(this.i, view2);
            }
        });
        c1().setFirstLayoutOnClickListener(new StressDetailView.a() { // from class: com.oplus.aiunit.vision.cml
            @Override // com.heytap.health.stress.view.StressDetailView.a
            public final void d(String str) {
                StressHistoryBaseFragment.S1(this.a, str);
            }
        });
        c1().setSecondLayoutOnClickListener(new StressDetailView.a() { // from class: com.oplus.aiunit.vision.dml
            @Override // com.heytap.health.stress.view.StressDetailView.a
            public final void d(String str) {
                StressHistoryBaseFragment.U1(this.a, str);
            }
        });
        c1().setThirdLayoutOnClickListener(new StressDetailView.a() { // from class: com.oplus.aiunit.vision.eml
            @Override // com.heytap.health.stress.view.StressDetailView.a
            public final void d(String str) {
                StressHistoryBaseFragment.X1(this.a, str);
            }
        });
        v1();
        View viewG013 = g0(R$id.top_line);
        Intrinsics.checkNotNullExpressionValue(viewG013, "findViewById(...)");
        this.mTopLine = (CommonScrollTopLineView) viewG013;
    }

    /* renamed from: j1, reason: from getter */
    public final int getMONTH_VALUE() {
        return this.MONTH_VALUE;
    }

    @NotNull
    public final OLiveData<List<StressDataStat>> k1() {
        return this.mOtherChartLiveData;
    }

    public final void l3(@NotNull String tag, long timestamp) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        rnl.c(this.TAG, tag + "-----, time: " + ((Object) DateFormat.format("yyyy-MM-dd HH:mm:ss", timestamp)));
    }

    public abstract void m3();

    @NotNull
    public final StressPercentPieView n1() {
        StressPercentPieView stressPercentPieView = this.mPercentView;
        if (stressPercentPieView != null) {
            return stressPercentPieView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mPercentView");
        return null;
    }

    public final void n3(float balance) {
        c1().k(R$string.health_stress_assess, bpl.a(getContext(), balance));
    }

    /* renamed from: o1, reason: from getter */
    public final long getMStartTime() {
        return this.mStartTime;
    }

    @NotNull
    public final TextView q1() {
        TextView textView = this.mTvStressDate;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mTvStressDate");
        return null;
    }

    public abstract void q3(@Nullable List<? extends StressDataStat> statList);

    @NotNull
    public final TextView r1() {
        TextView textView = this.mTvStressNoData;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mTvStressNoData");
        return null;
    }

    @NotNull
    public final TextView s1() {
        TextView textView = this.mTvStressRange;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mTvStressRange");
        return null;
    }

    @NotNull
    public final LocalDateTime s2(long timestamp) {
        LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(Instant.ofEpochMilli(timestamp), ZoneId.systemDefault());
        Intrinsics.checkNotNullExpressionValue(localDateTimeOfInstant, "ofInstant(...)");
        return localDateTimeOfInstant;
    }

    public abstract void s3(@Nullable StressBean stressBean);

    @NotNull
    public final TextView t1() {
        TextView textView = this.mTvStressRangeText;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mTvStressRangeText");
        return null;
    }

    public final void t2(final double xValue) {
        W0().moveToDataX(xValue);
        W0().postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.xll
            @Override // java.lang.Runnable
            public final void run() {
                StressHistoryBaseFragment.w2(this.i, xValue);
            }
        }, 100L);
    }

    public final void t3(long endTime) {
        ImageView imageView = this.mIvPrevious;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIvPrevious");
            imageView = null;
        }
        imageView.setVisibility(this.mLastStartTime > this.mStartTime ? 0 : 8);
        ImageView imageView3 = this.mIvNext;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIvNext");
        } else {
            imageView2 = imageView3;
        }
        imageView2.setVisibility(endTime > this.mLastEndTime ? 0 : 8);
    }

    /* renamed from: u1, reason: from getter */
    public final long getWEEK_TIME() {
        return this.WEEK_TIME;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void u3() {
        float f;
        if (this.selectEntry == null) {
            f = 1.0f;
        } else {
            float fCeil = (float) Math.ceil(W0().getLowestVisibleX());
            float fFloor = (float) Math.floor(W0().getHighestVisibleX());
            f2b.c(this.TAG, "onValueSelected entry:" + this.selectEntry + " ,low:" + fCeil + ", high:" + fFloor);
            Entry entry = this.selectEntry;
            Intrinsics.checkNotNull(entry);
            f = 0.0f;
            if (entry.getY() > 0.0f) {
                Entry entry2 = this.selectEntry;
                Intrinsics.checkNotNull(entry2);
                if (entry2.getX() <= fFloor) {
                    Entry entry3 = this.selectEntry;
                    Intrinsics.checkNotNull(entry3);
                    if (entry3.getX() < fCeil) {
                    }
                }
            }
        }
        float alpha = t1().getAlpha();
        f2b.c(this.TAG, "viewAlpha:" + f + " ,curAlpha:" + alpha);
        if (alpha == f) {
            return;
        }
        t1().setAlpha(f);
        s1().setAlpha(f);
        r1().setAlpha(f);
    }

    public abstract void v1();

    public abstract void x2();

    public abstract void z2();
}

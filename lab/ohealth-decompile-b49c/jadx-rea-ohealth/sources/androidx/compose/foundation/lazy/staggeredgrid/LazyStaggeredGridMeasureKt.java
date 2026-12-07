package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.foundation.lazy.layout.LazyLayoutMeasureScope;
import androidx.compose.foundation.lazy.layout.ObservableScopeInvalidator;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.layout.MeasureScope;
import androidx.compose.ui.layout.Placeable;
import androidx.compose.ui.unit.Constraints;
import androidx.compose.ui.unit.ConstraintsKt;
import androidx.compose.ui.unit.IntSizeKt;
import androidx.exifinterface.media.ExifInterface;
import com.heytap.accessory.constant.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0098\u0001\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0017\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0082\b\u001a5\u0010\t\u001a\u0002H\n\"\u0004\b\u0000\u0010\n2\u0006\u0010\u000b\u001a\u00020\f2\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u0002H\n0\u000e¢\u0006\u0002\b\u000fH\u0083\b¢\u0006\u0002\u0010\u0010\u001aR\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012*\u00020\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u000e2!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00010\u000e2\u0006\u0010\u001a\u001a\u00020\u0001H\u0083\b\u001a;\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012*\u00020\u00142\u0012\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u001e0\u001d2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0003H\u0002¢\u0006\u0002\u0010\"\u001a\u001d\u0010#\u001a\u00020\b*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u001e0\u001dH\u0002¢\u0006\u0002\u0010$\u001a\u001c\u0010%\u001a\u00020\u0005*\u00020\u00142\u0006\u0010&\u001a\u00020 2\u0006\u0010'\u001a\u00020\u0003H\u0002\u001a7\u0010(\u001a\u00020\u0005\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u00122\b\b\u0002\u0010)\u001a\u00020\u00012\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u00020\u00050\u000eH\u0082\b\u001a\u001c\u0010+\u001a\u00020\u0003*\u00020\u00142\u0006\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u0003H\u0002\u001a+\u0010.\u001a\u00020\u0005*\u00020/2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00050\u000eH\u0082\bø\u0001\u0000¢\u0006\u0004\b0\u00101\u001a\f\u00102\u001a\u00020\u0003*\u00020 H\u0002\u001a2\u00103\u001a\u00020\u0003\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0\u001d2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u00020\u00030\u000eH\u0082\b¢\u0006\u0002\u00104\u001a\u0016\u00105\u001a\u00020\u0003*\u00020 2\b\b\u0002\u00106\u001a\u00020\u0003H\u0000\u001a\u001e\u00107\u001a\u00020\u0003*\u00020 2\u0006\u00108\u001a\u00020/H\u0002ø\u0001\u0000¢\u0006\u0004\b9\u0010:\u001a,\u0010;\u001a\u00020<*\u00020\u00142\u0006\u0010=\u001a\u00020\u00032\u0006\u0010>\u001a\u00020 2\u0006\u0010?\u001a\u00020 2\u0006\u0010@\u001a\u00020\u0001H\u0003\u001a\u0084\u0001\u0010A\u001a\u00020<*\u00020\f2\u0006\u0010B\u001a\u00020C2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00030\u00122\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u00020\u00012\u0006\u0010L\u001a\u00020\u00012\u0006\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020\u00032\u0006\u0010P\u001a\u00020\u00032\u0006\u0010Q\u001a\u00020\u00032\u0006\u0010R\u001a\u00020\u00032\u0006\u0010S\u001a\u00020TH\u0001ø\u0001\u0000¢\u0006\u0004\bU\u0010V\u001a\u0014\u0010W\u001a\u00020\u0005*\u00020 2\u0006\u0010X\u001a\u00020\u0003H\u0002\u001a!\u0010Y\u001a\u00020 *\u00020 2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u000eH\u0082\b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006Z"}, d2 = {"DebugLoggingEnabled", "", "Unset", "", "debugLog", "", "message", "Lkotlin/Function0;", "", "withDebugLogging", ExifInterface.GPS_DIRECTION_TRUE, "scope", "Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "calculateExtraItems", "", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasuredItem;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext;", "position", "filter", "Lkotlin/ParameterName;", "name", "itemIndex", "beforeVisibleBounds", "calculateVisibleItems", "measuredItems", "", "Lkotlin/collections/ArrayDeque;", "itemScrollOffsets", "", "mainAxisLayoutSize", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext;[Lkotlin/collections/ArrayDeque;[II)Ljava/util/List;", "debugRender", "([Lkotlin/collections/ArrayDeque;)Ljava/lang/String;", "ensureIndicesInRange", "indices", "itemCount", "fastForEach", "reverse", Constants.EXTRA_INTENT_ACTION, "findPreviousItemIndex", "item", "lane", "forEach", "Landroidx/compose/foundation/lazy/staggeredgrid/SpanRange;", "forEach-nIS5qE8", "(JLkotlin/jvm/functions/Function1;)V", "indexOfMaxValue", "indexOfMinBy", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)I", "indexOfMinValue", "minBound", "maxInRange", "indexRange", "maxInRange-jy6DScQ", "([IJ)I", "measure", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "initialScrollDelta", "initialItemIndices", "initialItemOffsets", "canRestartMeasure", "measureStaggeredGrid", "state", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "pinnedItems", "itemProvider", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;", "resolvedSlots", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "isVertical", "reverseLayout", "contentOffset", "Landroidx/compose/ui/unit/IntOffset;", "mainAxisAvailableSize", "mainAxisSpacing", "beforeContentPadding", "afterContentPadding", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "measureStaggeredGrid-sdzDtKU", "(Landroidx/compose/foundation/lazy/layout/LazyLayoutMeasureScope;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Ljava/util/List;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProvider;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridSlots;JZZJIIIILkotlinx/coroutines/CoroutineScope;)Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "offsetBy", "delta", "transform", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyStaggeredGridMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureKt\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n+ 3 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot\n+ 4 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext\n+ 5 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/SpanRange\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 8 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1206:1\n51#1,9:1217\n73#1,4:1226\n938#1:1243\n939#1,3:1248\n73#1,4:1251\n73#1,4:1255\n73#1,4:1259\n938#1:1270\n939#1,3:1275\n73#1,4:1286\n73#1,4:1290\n938#1:1311\n939#1,3:1316\n73#1,4:1321\n73#1,4:1327\n73#1,4:1331\n938#1:1352\n939#1,3:1357\n73#1,4:1360\n73#1,4:1364\n998#1,4:1368\n73#1,4:1372\n73#1,4:1376\n907#1,3:1380\n925#1:1383\n910#1:1388\n911#1,9:1391\n926#1:1407\n921#1:1408\n907#1,3:1409\n925#1:1412\n910#1:1417\n911#1,9:1420\n926#1:1436\n921#1:1437\n73#1,4:1438\n61#1:1446\n971#1,11:1450\n938#1:1461\n939#1,3:1466\n925#1:1469\n926#1:1482\n938#1:1511\n939#1,3:1516\n495#2,4:1207\n500#2:1216\n129#3,5:1211\n239#4:1230\n236#4:1231\n236#4:1237\n239#4:1263\n236#4:1264\n236#4:1280\n239#4:1298\n236#4:1299\n236#4:1305\n239#4:1339\n236#4:1340\n236#4:1346\n934#5:1232\n933#5:1233\n932#5:1235\n934#5:1238\n933#5:1239\n932#5:1241\n932#5:1244\n933#5:1246\n934#5:1265\n933#5:1266\n932#5:1268\n932#5:1271\n933#5:1273\n932#5:1278\n934#5:1281\n933#5:1282\n932#5:1284\n934#5:1300\n933#5:1301\n932#5:1303\n934#5:1306\n933#5:1307\n932#5:1309\n932#5:1312\n933#5:1314\n932#5:1319\n934#5:1341\n933#5:1342\n932#5:1344\n934#5:1347\n933#5:1348\n932#5:1350\n932#5:1353\n933#5:1355\n932#5:1462\n933#5:1464\n932#5:1507\n933#5:1509\n932#5:1512\n933#5:1514\n62#6:1234\n55#6:1236\n62#6:1240\n55#6:1242\n55#6:1245\n62#6:1247\n62#6:1267\n55#6:1269\n55#6:1272\n62#6:1274\n55#6:1279\n62#6:1283\n55#6:1285\n62#6:1302\n55#6:1304\n62#6:1308\n55#6:1310\n55#6:1313\n62#6:1315\n55#6:1320\n62#6:1343\n55#6:1345\n62#6:1349\n55#6:1351\n55#6:1354\n62#6:1356\n55#6:1463\n62#6:1465\n55#6:1508\n62#6:1510\n55#6:1513\n62#6:1515\n12774#7,2:1294\n12541#7,2:1296\n12774#7,2:1325\n12583#7,2:1335\n12774#7,2:1337\n12583#7,2:1389\n12583#7,2:1418\n12774#7,2:1442\n12583#7,2:1444\n12744#7,2:1448\n51#8,4:1384\n56#8:1400\n33#8,6:1401\n51#8,4:1413\n56#8:1429\n33#8,6:1430\n51#8,6:1470\n33#8,6:1476\n51#8,6:1483\n33#8,6:1489\n51#8,6:1495\n33#8,6:1501\n1#9:1447\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureKt\n*L\n249#1:1217,9\n312#1:1226,4\n357#1:1243\n357#1:1248,3\n369#1:1251,4\n411#1:1255,4\n449#1:1259,4\n477#1:1270\n477#1:1275,3\n495#1:1286,4\n498#1:1290,4\n531#1:1311\n531#1:1316,3\n549#1:1321,4\n571#1:1327,4\n574#1:1331,4\n638#1:1352\n638#1:1357,3\n676#1:1360,4\n679#1:1364,4\n696#1:1368,4\n700#1:1372,4\n722#1:1376,4\n752#1:1380,3\n752#1:1383\n752#1:1388\n752#1:1391,9\n752#1:1407\n752#1:1408\n782#1:1409,3\n782#1:1412\n782#1:1417\n782#1:1420,9\n782#1:1436\n782#1:1437\n813#1:1438,4\n249#1:1446\n871#1:1450,11\n894#1:1461\n894#1:1466,3\n909#1:1469\n909#1:1482\n951#1:1511\n951#1:1516,3\n114#1:1207,4\n114#1:1216\n114#1:1211,5\n349#1:1230\n349#1:1231\n356#1:1237\n475#1:1263\n475#1:1264\n488#1:1280\n522#1:1298\n522#1:1299\n526#1:1305\n630#1:1339\n630#1:1340\n637#1:1346\n349#1:1232\n349#1:1233\n349#1:1235\n356#1:1238\n356#1:1239\n356#1:1241\n357#1:1244\n357#1:1246\n475#1:1265\n475#1:1266\n475#1:1268\n477#1:1271\n477#1:1273\n483#1:1278\n488#1:1281\n488#1:1282\n488#1:1284\n522#1:1300\n522#1:1301\n522#1:1303\n526#1:1306\n526#1:1307\n526#1:1309\n531#1:1312\n531#1:1314\n541#1:1319\n630#1:1341\n630#1:1342\n630#1:1344\n637#1:1347\n637#1:1348\n637#1:1350\n638#1:1353\n638#1:1355\n894#1:1462\n894#1:1464\n938#1:1507\n938#1:1509\n951#1:1512\n951#1:1514\n349#1:1234\n349#1:1236\n356#1:1240\n356#1:1242\n357#1:1245\n357#1:1247\n475#1:1267\n475#1:1269\n477#1:1272\n477#1:1274\n483#1:1279\n488#1:1283\n488#1:1285\n522#1:1302\n522#1:1304\n526#1:1308\n526#1:1310\n531#1:1313\n531#1:1315\n541#1:1320\n630#1:1343\n630#1:1345\n637#1:1349\n637#1:1351\n638#1:1354\n638#1:1356\n894#1:1463\n894#1:1465\n938#1:1508\n938#1:1510\n951#1:1513\n951#1:1515\n507#1:1294,2\n510#1:1296,2\n567#1:1325,2\n581#1:1335,2\n589#1:1337,2\n765#1:1389,2\n798#1:1418,2\n831#1:1442,2\n832#1:1444,2\n869#1:1448,2\n752#1:1384,4\n752#1:1400\n752#1:1401,6\n782#1:1413,4\n782#1:1429\n782#1:1430,6\n909#1:1470,6\n909#1:1476,6\n925#1:1483,6\n925#1:1489,6\n925#1:1495,6\n925#1:1501,6\n*E\n"})
/* loaded from: classes.dex */
public final class LazyStaggeredGridMeasureKt {
    private static final boolean DebugLoggingEnabled = false;
    private static final int Unset = Integer.MIN_VALUE;

    @ExperimentalFoundationApi
    private static final List<LazyStaggeredGridMeasuredItem> calculateExtraItems(LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, Function1<? super LazyStaggeredGridMeasuredItem, Unit> function1, Function1<? super Integer, Boolean> function12, boolean z) {
        List<Integer> pinnedItems = lazyStaggeredGridMeasureContext.getPinnedItems();
        ArrayList arrayList = null;
        if (z) {
            int size = pinnedItems.size() - 1;
            if (size >= 0) {
                while (true) {
                    int i = size - 1;
                    int iIntValue = pinnedItems.get(size).intValue();
                    if (function12.invoke(Integer.valueOf(iIntValue)).booleanValue()) {
                        long jM751getSpanRangelOCCd4c = lazyStaggeredGridMeasureContext.m751getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext.getItemProvider(), iIntValue, 0);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM759getAndMeasurejy6DScQ = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m759getAndMeasurejy6DScQ(iIntValue, jM751getSpanRangelOCCd4c);
                        function1.invoke(lazyStaggeredGridMeasuredItemM759getAndMeasurejy6DScQ);
                        arrayList.add(lazyStaggeredGridMeasuredItemM759getAndMeasurejy6DScQ);
                    }
                    if (i < 0) {
                        break;
                    }
                    size = i;
                }
            }
        } else {
            int size2 = pinnedItems.size();
            for (int i2 = 0; i2 < size2; i2++) {
                int iIntValue2 = pinnedItems.get(i2).intValue();
                if (function12.invoke(Integer.valueOf(iIntValue2)).booleanValue()) {
                    long jM751getSpanRangelOCCd4c2 = lazyStaggeredGridMeasureContext.m751getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext.getItemProvider(), iIntValue2, 0);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM759getAndMeasurejy6DScQ2 = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m759getAndMeasurejy6DScQ(iIntValue2, jM751getSpanRangelOCCd4c2);
                    function1.invoke(lazyStaggeredGridMeasuredItemM759getAndMeasurejy6DScQ2);
                    arrayList.add(lazyStaggeredGridMeasuredItemM759getAndMeasurejy6DScQ2);
                }
            }
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    private static final List<LazyStaggeredGridMeasuredItem> calculateVisibleItems(LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, ArrayDeque<LazyStaggeredGridMeasuredItem>[] arrayDequeArr, int[] iArr, int i) {
        int size = 0;
        for (ArrayDeque<LazyStaggeredGridMeasuredItem> arrayDeque : arrayDequeArr) {
            size += arrayDeque.size();
        }
        ArrayList arrayList = new ArrayList(size);
        while (true) {
            for (ArrayDeque<LazyStaggeredGridMeasuredItem> arrayDeque2 : arrayDequeArr) {
                if (!arrayDeque2.isEmpty()) {
                    int length = arrayDequeArr.length;
                    int i2 = -1;
                    int i3 = Integer.MAX_VALUE;
                    for (int i4 = 0; i4 < length; i4++) {
                        LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemFirstOrNull = arrayDequeArr[i4].firstOrNull();
                        int index = lazyStaggeredGridMeasuredItemFirstOrNull != null ? lazyStaggeredGridMeasuredItemFirstOrNull.getIndex() : Integer.MAX_VALUE;
                        if (i3 > index) {
                            i2 = i4;
                            i3 = index;
                        }
                    }
                    LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemRemoveFirst = arrayDequeArr[i2].removeFirst();
                    if (lazyStaggeredGridMeasuredItemRemoveFirst.getLane() == i2) {
                        long jM764constructorimpl = SpanRange.m764constructorimpl(lazyStaggeredGridMeasuredItemRemoveFirst.getLane(), lazyStaggeredGridMeasuredItemRemoveFirst.getSpan());
                        int iM754maxInRangejy6DScQ = m754maxInRangejy6DScQ(iArr, jM764constructorimpl);
                        int i5 = lazyStaggeredGridMeasureContext.getResolvedSlots().getPositions()[i2];
                        if (lazyStaggeredGridMeasuredItemRemoveFirst.getPlaceablesCount() != 0) {
                            lazyStaggeredGridMeasuredItemRemoveFirst.position(iM754maxInRangejy6DScQ, i5, i);
                            arrayList.add(lazyStaggeredGridMeasuredItemRemoveFirst);
                            int i6 = (int) (jM764constructorimpl & 4294967295L);
                            for (int i7 = (int) (jM764constructorimpl >> 32); i7 < i6; i7++) {
                                iArr[i7] = lazyStaggeredGridMeasuredItemRemoveFirst.getSizeWithSpacings() + iM754maxInRangejy6DScQ;
                            }
                        }
                    }
                }
            }
            return arrayList;
        }
    }

    private static final void debugLog(Function0<String> function0) {
    }

    private static final String debugRender(ArrayDeque<LazyStaggeredGridMeasuredItem>[] arrayDequeArr) {
        return "";
    }

    private static final void ensureIndicesInRange(LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, int[] iArr, int i) {
        int length = iArr.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i2 = length - 1;
            while (true) {
                if (iArr[length] < i && lazyStaggeredGridMeasureContext.getLaneInfo().assignedToLane(iArr[length], length)) {
                    break;
                } else {
                    iArr[length] = findPreviousItemIndex(lazyStaggeredGridMeasureContext, iArr[length], length);
                }
            }
            if (iArr[length] >= 0 && !lazyStaggeredGridMeasureContext.isFullSpan(lazyStaggeredGridMeasureContext.getItemProvider(), iArr[length])) {
                lazyStaggeredGridMeasureContext.getLaneInfo().setLane(iArr[length], length);
            }
            if (i2 < 0) {
                return;
            } else {
                length = i2;
            }
        }
    }

    private static final <T> void fastForEach(List<? extends T> list, boolean z, Function1<? super T, Unit> function1) {
        if (!z) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                function1.invoke(list.get(i));
            }
            return;
        }
        int size2 = list.size() - 1;
        if (size2 < 0) {
            return;
        }
        while (true) {
            int i2 = size2 - 1;
            function1.invoke(list.get(size2));
            if (i2 < 0) {
                return;
            } else {
                size2 = i2;
            }
        }
    }

    public static /* synthetic */ void fastForEach$default(List list, boolean z, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if (!z) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                function1.invoke(list.get(i2));
            }
            return;
        }
        int size2 = list.size() - 1;
        if (size2 < 0) {
            return;
        }
        while (true) {
            int i3 = size2 - 1;
            function1.invoke(list.get(size2));
            if (i3 < 0) {
                return;
            } else {
                size2 = i3;
            }
        }
    }

    private static final int findPreviousItemIndex(LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, int i, int i2) {
        return lazyStaggeredGridMeasureContext.getLaneInfo().findPreviousItemIndex(i, i2);
    }

    /* renamed from: forEach-nIS5qE8, reason: not valid java name */
    private static final void m753forEachnIS5qE8(long j, Function1<? super Integer, Unit> function1) {
        int i = (int) (j & 4294967295L);
        for (int i2 = (int) (j >> 32); i2 < i; i2++) {
            function1.invoke(Integer.valueOf(i2));
        }
    }

    private static final int indexOfMaxValue(int[] iArr) {
        int length = iArr.length;
        int i = -1;
        int i2 = Integer.MIN_VALUE;
        for (int i3 = 0; i3 < length; i3++) {
            int i4 = iArr[i3];
            if (i2 < i4) {
                i = i3;
                i2 = i4;
            }
        }
        return i;
    }

    private static final <T> int indexOfMinBy(T[] tArr, Function1<? super T, Integer> function1) {
        int length = tArr.length;
        int i = -1;
        int i2 = Integer.MAX_VALUE;
        for (int i3 = 0; i3 < length; i3++) {
            int iIntValue = function1.invoke(tArr[i3]).intValue();
            if (i2 > iIntValue) {
                i = i3;
                i2 = iIntValue;
            }
        }
        return i;
    }

    public static final int indexOfMinValue(@NotNull int[] iArr, int i) {
        int length = iArr.length;
        int i2 = -1;
        int i3 = Integer.MAX_VALUE;
        for (int i4 = 0; i4 < length; i4++) {
            int i5 = i + 1;
            int i6 = iArr[i4];
            if (i5 <= i6 && i6 < i3) {
                i2 = i4;
                i3 = i6;
            }
        }
        return i2;
    }

    public static /* synthetic */ int indexOfMinValue$default(int[] iArr, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = Integer.MIN_VALUE;
        }
        return indexOfMinValue(iArr, i);
    }

    /* renamed from: maxInRange-jy6DScQ, reason: not valid java name */
    private static final int m754maxInRangejy6DScQ(int[] iArr, long j) {
        int i = (int) (j & 4294967295L);
        int iMax = Integer.MIN_VALUE;
        for (int i2 = (int) (j >> 32); i2 < i; i2++) {
            iMax = Math.max(iMax, iArr[i2]);
        }
        return iMax;
    }

    /* JADX WARN: Code restructure failed: missing block: B:143:0x02ee, code lost:
    
        r2 = indexOfMinValue$default(r9, 0, 1, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x02f9, code lost:
    
        if (r2 == indexOfMaxValue(r28)) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x02fb, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x02fc, code lost:
    
        r3 = r28[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x02ff, code lost:
    
        if (r3 != (-1)) goto L149;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0301, code lost:
    
        r3 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0302, code lost:
    
        r10 = r39;
        r3 = findPreviousItemIndex(r10, r3, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0308, code lost:
    
        if (r3 >= 0) goto L165;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x030a, code lost:
    
        r4 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x030c, code lost:
    
        if (r0 != false) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0312, code lost:
    
        if (measure$lambda$38$misalignedStart(r4, r10, r9, r2) == false) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0314, code lost:
    
        if (r43 == false) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0316, code lost:
    
        r10.getLaneInfo().reset();
        r0 = r4.length;
        r1 = new int[r0];
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0321, code lost:
    
        if (r3 >= r0) goto L420;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0323, code lost:
    
        r1[r3] = -1;
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x032a, code lost:
    
        r0 = r9.length;
        r3 = new int[r0];
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x032e, code lost:
    
        if (r4 >= r0) goto L421;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0330, code lost:
    
        r3[r4] = r9[r2];
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x033c, code lost:
    
        return measure(r10, r8, r1, r3, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0348, code lost:
    
        r4 = r28;
        r42 = r0;
        r40 = r1;
        r0 = r10.m751getSpanRangelOCCd4c(r10.getItemProvider(), r3, r2);
        r2 = r10.getLaneInfo();
        r7 = r11;
        r26 = r12;
        r11 = (int) (r0 & 4294967295L);
        r12 = r14;
        r28 = r15;
        r14 = (int) (r0 >> 32);
        r15 = r11 - r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x036b, code lost:
    
        if (r15 == 1) goto L168;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x036d, code lost:
    
        r7 = -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x036f, code lost:
    
        r7 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0370, code lost:
    
        r2.setLane(r3, r7);
        r2 = r10.getMeasuredItemProvider().m759getAndMeasurejy6DScQ(r3, r0);
        r0 = m754maxInRangejy6DScQ(r9, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0380, code lost:
    
        if (r15 == 1) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0382, code lost:
    
        r1 = r10.getLaneInfo().getGaps(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x038b, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x038c, code lost:
    
        r7 = r42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x038e, code lost:
    
        if (r14 >= r11) goto L417;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0392, code lost:
    
        if (r9[r14] == r0) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0394, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0395, code lost:
    
        r27[r14].addFirst(r2);
        r4[r14] = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x039c, code lost:
    
        if (r1 != null) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x039e, code lost:
    
        r15 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x03a0, code lost:
    
        r15 = r1[r14];
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x03a2, code lost:
    
        r9[r14] = (r0 + r2.getSizeWithSpacings()) + r15;
        r14 = r14 + 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:291:0x05ec  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x061a  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x06ab  */
    @ExperimentalFoundationApi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final LazyStaggeredGridMeasureResult measure(LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, int i, int[] iArr, int[] iArr2, boolean z) {
        int i2;
        int iIndexOf;
        int i3;
        int i4;
        int i5;
        final LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext2;
        int[] iArr3;
        int[] iArr4;
        int i6;
        int i7;
        int i8;
        int i9;
        List list;
        int[] iArr5;
        int i10;
        int[] iArr6;
        int i11;
        int i12;
        int i13;
        boolean z2;
        int[] iArr7;
        List listEmptyList;
        boolean z3;
        boolean z4;
        boolean z5;
        List list2;
        int[] iArr8;
        List<Integer> list3;
        boolean z6;
        int i14;
        int i15;
        int i16;
        boolean z7;
        int i17;
        int[] gaps;
        LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext3 = lazyStaggeredGridMeasureContext;
        LazyLayoutMeasureScope measureScope = lazyStaggeredGridMeasureContext3.getMeasureScope();
        int itemCount = lazyStaggeredGridMeasureContext3.getItemProvider().getItemCount();
        if (itemCount <= 0 || lazyStaggeredGridMeasureContext3.getLaneCount() == 0) {
            return new LazyStaggeredGridMeasureResult(iArr, iArr2, 0.0f, MeasureScope.layout$default(measureScope, Constraints.m4328getMinWidthimpl(lazyStaggeredGridMeasureContext3.getConstraints()), Constraints.m4327getMinHeightimpl(lazyStaggeredGridMeasureContext3.getConstraints()), null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureKt$measure$1$1
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull Placeable.PlacementScope placementScope) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                    invoke2(placementScope);
                    return Unit.INSTANCE;
                }
            }, 4, null), false, lazyStaggeredGridMeasureContext.getIsVertical(), false, itemCount, CollectionsKt.emptyList(), IntSizeKt.IntSize(Constraints.m4328getMinWidthimpl(lazyStaggeredGridMeasureContext.getConstraints()), Constraints.m4327getMinHeightimpl(lazyStaggeredGridMeasureContext.getConstraints())), -lazyStaggeredGridMeasureContext.getBeforeContentPadding(), lazyStaggeredGridMeasureContext.getMainAxisAvailableSize() + lazyStaggeredGridMeasureContext.getAfterContentPadding(), lazyStaggeredGridMeasureContext.getBeforeContentPadding(), lazyStaggeredGridMeasureContext.getAfterContentPadding(), lazyStaggeredGridMeasureContext.getMainAxisSpacing(), null);
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
        String str = "copyOf(this, size)";
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, size)");
        int[] iArrCopyOf2 = Arrays.copyOf(iArr2, iArr2.length);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf2, "copyOf(this, size)");
        ensureIndicesInRange(lazyStaggeredGridMeasureContext3, iArrCopyOf, itemCount);
        offsetBy(iArrCopyOf2, -i);
        int laneCount = lazyStaggeredGridMeasureContext3.getLaneCount();
        ArrayDeque[] arrayDequeArr = new ArrayDeque[laneCount];
        for (int i18 = 0; i18 < laneCount; i18++) {
            arrayDequeArr[i18] = new ArrayDeque(16);
        }
        offsetBy(iArrCopyOf2, -lazyStaggeredGridMeasureContext3.getBeforeContentPadding());
        boolean z8 = false;
        while (true) {
            if (!measure$lambda$38$hasSpaceBeforeFirst(iArrCopyOf, iArrCopyOf2, lazyStaggeredGridMeasureContext3)) {
                i2 = 0;
                iIndexOf = -1;
                break;
            }
            iIndexOf = indexOfMaxValue(iArrCopyOf);
            int i19 = iArrCopyOf[iIndexOf];
            int length = iArrCopyOf2.length;
            i2 = 0;
            for (int i20 = 0; i20 < length; i20++) {
                if (iArrCopyOf[i20] != iArrCopyOf[iIndexOf]) {
                    int i21 = iArrCopyOf2[i20];
                    int i22 = iArrCopyOf2[iIndexOf];
                    if (i21 < i22) {
                        iArrCopyOf2[i20] = i22;
                    }
                }
            }
            int iFindPreviousItemIndex = findPreviousItemIndex(lazyStaggeredGridMeasureContext3, i19, iIndexOf);
            if (iFindPreviousItemIndex < 0) {
                break;
            }
            long jM751getSpanRangelOCCd4c = lazyStaggeredGridMeasureContext3.m751getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext3.getItemProvider(), iFindPreviousItemIndex, iIndexOf);
            boolean z9 = z8;
            int i23 = (int) (jM751getSpanRangelOCCd4c & 4294967295L);
            int i24 = itemCount;
            int i25 = (int) (jM751getSpanRangelOCCd4c >> 32);
            int i26 = i23 - i25;
            lazyStaggeredGridMeasureContext3.getLaneInfo().setLane(iFindPreviousItemIndex, i26 != 1 ? -2 : i25);
            LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM759getAndMeasurejy6DScQ = lazyStaggeredGridMeasureContext3.getMeasuredItemProvider().m759getAndMeasurejy6DScQ(iFindPreviousItemIndex, jM751getSpanRangelOCCd4c);
            int iM754maxInRangejy6DScQ = m754maxInRangejy6DScQ(iArrCopyOf2, jM751getSpanRangelOCCd4c);
            int[] gaps2 = i26 != 1 ? lazyStaggeredGridMeasureContext3.getLaneInfo().getGaps(iFindPreviousItemIndex) : null;
            boolean z10 = z9;
            while (i25 < i23) {
                iArrCopyOf[i25] = iFindPreviousItemIndex;
                int sizeWithSpacings = iM754maxInRangejy6DScQ + lazyStaggeredGridMeasuredItemM759getAndMeasurejy6DScQ.getSizeWithSpacings() + (gaps2 == null ? 0 : gaps2[i25]);
                iArrCopyOf2[i25] = sizeWithSpacings;
                if (lazyStaggeredGridMeasureContext3.getMainAxisAvailableSize() + sizeWithSpacings <= 0) {
                    z10 = true;
                }
                i25++;
            }
            z8 = z10;
            itemCount = i24;
        }
        boolean z11 = z8;
        int i27 = itemCount;
        int i28 = -lazyStaggeredGridMeasureContext3.getBeforeContentPadding();
        int i29 = iArrCopyOf2[i2];
        if (i29 < i28) {
            offsetBy(iArrCopyOf2, i28 - i29);
            i3 = i + i29;
        } else {
            i3 = i;
        }
        offsetBy(iArrCopyOf2, lazyStaggeredGridMeasureContext3.getBeforeContentPadding());
        int i30 = -1;
        if (iIndexOf == -1) {
            iIndexOf = ArraysKt.indexOf(iArrCopyOf, i2);
        }
        if (iIndexOf != -1 && measure$lambda$38$misalignedStart(iArrCopyOf, lazyStaggeredGridMeasureContext3, iArrCopyOf2, iIndexOf) && z) {
            lazyStaggeredGridMeasureContext3.getLaneInfo().reset();
            int length2 = iArrCopyOf.length;
            int[] iArr9 = new int[length2];
            int i31 = 0;
            while (i31 < length2) {
                iArr9[i31] = i30;
                i31++;
                i30 = -1;
            }
            int length3 = iArrCopyOf2.length;
            int[] iArr10 = new int[length3];
            for (int i32 = 0; i32 < length3; i32++) {
                iArr10[i32] = iArrCopyOf2[iIndexOf];
            }
            return measure(lazyStaggeredGridMeasureContext3, i3, iArr9, iArr10, false);
        }
        int[] iArrCopyOf3 = Arrays.copyOf(iArrCopyOf, iArrCopyOf.length);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf3, "copyOf(this, size)");
        int length4 = iArrCopyOf2.length;
        int[] iArr11 = new int[length4];
        for (int i33 = 0; i33 < length4; i33++) {
            iArr11[i33] = -iArrCopyOf2[i33];
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(lazyStaggeredGridMeasureContext3.getMainAxisAvailableSize() + lazyStaggeredGridMeasureContext3.getAfterContentPadding(), 0);
        int iIndexOfMinValue$default = indexOfMinValue$default(iArrCopyOf3, 0, 1, null);
        int laneCount2 = 0;
        int i34 = -1;
        boolean z12 = z11;
        while (iIndexOfMinValue$default != i34 && laneCount2 < lazyStaggeredGridMeasureContext3.getLaneCount()) {
            int i35 = iArrCopyOf3[iIndexOfMinValue$default];
            int iIndexOfMinValue = indexOfMinValue(iArrCopyOf3, i35);
            laneCount2++;
            if (i35 >= 0) {
                long jM751getSpanRangelOCCd4c2 = lazyStaggeredGridMeasureContext3.m751getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext3.getItemProvider(), i35, iIndexOfMinValue$default);
                int i36 = i28;
                LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM759getAndMeasurejy6DScQ2 = lazyStaggeredGridMeasureContext3.getMeasuredItemProvider().m759getAndMeasurejy6DScQ(i35, jM751getSpanRangelOCCd4c2);
                int i37 = i27;
                LazyStaggeredGridLaneInfo laneInfo = lazyStaggeredGridMeasureContext3.getLaneInfo();
                ArrayDeque[] arrayDequeArr2 = arrayDequeArr;
                int[] iArr12 = iArrCopyOf;
                int i38 = (int) (jM751getSpanRangelOCCd4c2 & 4294967295L);
                int i39 = i3;
                int i40 = (int) (jM751getSpanRangelOCCd4c2 >> 32);
                int i41 = i38 - i40;
                laneInfo.setLane(i35, i41 != 1 ? -2 : i40);
                int iM754maxInRangejy6DScQ2 = m754maxInRangejy6DScQ(iArr11, jM751getSpanRangelOCCd4c2) + lazyStaggeredGridMeasuredItemM759getAndMeasurejy6DScQ2.getSizeWithSpacings();
                for (int i42 = i40; i42 < i38; i42++) {
                    iArr11[i42] = iM754maxInRangejy6DScQ2;
                    iArrCopyOf3[i42] = i35;
                    arrayDequeArr2[i42].addLast(lazyStaggeredGridMeasuredItemM759getAndMeasurejy6DScQ2);
                }
                if (iArr11[i40] <= i36 + lazyStaggeredGridMeasureContext.getMainAxisSpacing()) {
                    lazyStaggeredGridMeasuredItemM759getAndMeasurejy6DScQ2.setVisible(false);
                    z12 = true;
                }
                if (i41 != 1) {
                    laneCount2 = lazyStaggeredGridMeasureContext.getLaneCount();
                    lazyStaggeredGridMeasureContext3 = lazyStaggeredGridMeasureContext;
                } else {
                    lazyStaggeredGridMeasureContext3 = lazyStaggeredGridMeasureContext;
                    laneCount2 = laneCount2;
                }
                i28 = i36;
                i27 = i37;
                i3 = i39;
                iIndexOfMinValue$default = iIndexOfMinValue;
                arrayDequeArr = arrayDequeArr2;
                iArrCopyOf = iArr12;
                i34 = -1;
            } else {
                i34 = -1;
                lazyStaggeredGridMeasureContext3 = lazyStaggeredGridMeasureContext;
                iIndexOfMinValue$default = iIndexOfMinValue;
            }
        }
        ArrayDeque[] arrayDequeArr3 = arrayDequeArr;
        int[] iArr13 = iArrCopyOf;
        int i43 = i28;
        int i44 = i27;
        int i45 = i3;
        loop9: while (true) {
            int i46 = 0;
            while (true) {
                if (i46 >= length4) {
                    for (int i47 = 0; i47 < laneCount; i47++) {
                        if (!arrayDequeArr3[i47].isEmpty()) {
                            i4 = i44;
                            i5 = 1;
                            break loop9;
                        }
                    }
                } else {
                    int i48 = iArr11[i46];
                    if (i48 < iCoerceAtLeast || i48 <= 0) {
                        break;
                    }
                    i46++;
                }
            }
            i5 = 1;
            int iIndexOfMinValue$default2 = indexOfMinValue$default(iArr11, 0, 1, null);
            int iMaxOrThrow = ArraysKt.maxOrThrow(iArrCopyOf3) + 1;
            i4 = i44;
            if (iMaxOrThrow >= i4) {
                break;
            }
            int i49 = i43;
            int[] iArr14 = iArrCopyOf2;
            int[] iArr15 = iArrCopyOf3;
            int i50 = length4;
            ArrayDeque[] arrayDequeArr4 = arrayDequeArr3;
            int i51 = iCoerceAtLeast;
            long jM751getSpanRangelOCCd4c3 = lazyStaggeredGridMeasureContext.m751getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext.getItemProvider(), iMaxOrThrow, iIndexOfMinValue$default2);
            int i52 = (int) (jM751getSpanRangelOCCd4c3 & 4294967295L);
            String str2 = str;
            int i53 = (int) (jM751getSpanRangelOCCd4c3 >> 32);
            int i54 = i52 - i53;
            lazyStaggeredGridMeasureContext.getLaneInfo().setLane(iMaxOrThrow, i54 != 1 ? -2 : i53);
            LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM759getAndMeasurejy6DScQ3 = lazyStaggeredGridMeasureContext.getMeasuredItemProvider().m759getAndMeasurejy6DScQ(iMaxOrThrow, jM751getSpanRangelOCCd4c3);
            int iM754maxInRangejy6DScQ3 = m754maxInRangejy6DScQ(iArr11, jM751getSpanRangelOCCd4c3);
            if (i54 != 1) {
                gaps = lazyStaggeredGridMeasureContext.getLaneInfo().getGaps(iMaxOrThrow);
                if (gaps == null) {
                    gaps = new int[lazyStaggeredGridMeasureContext.getLaneCount()];
                }
            } else {
                gaps = null;
            }
            for (int i55 = i53; i55 < i52; i55++) {
                if (gaps != null) {
                    gaps[i55] = iM754maxInRangejy6DScQ3 - iArr11[i55];
                }
                iArr15[i55] = iMaxOrThrow;
                iArr11[i55] = iM754maxInRangejy6DScQ3 + lazyStaggeredGridMeasuredItemM759getAndMeasurejy6DScQ3.getSizeWithSpacings();
                arrayDequeArr4[i55].addLast(lazyStaggeredGridMeasuredItemM759getAndMeasurejy6DScQ3);
            }
            lazyStaggeredGridMeasureContext.getLaneInfo().setGaps(iMaxOrThrow, gaps);
            if (iArr11[i53] <= lazyStaggeredGridMeasureContext.getMainAxisSpacing() + i49) {
                lazyStaggeredGridMeasuredItemM759getAndMeasurejy6DScQ3.setVisible(false);
            }
            i43 = i49;
            i44 = i4;
            str = str2;
            length4 = i50;
            iCoerceAtLeast = i51;
            iArrCopyOf3 = iArr15;
            arrayDequeArr3 = arrayDequeArr4;
            iArrCopyOf2 = iArr14;
        }
        int i56 = 0;
        while (i56 < laneCount) {
            ArrayDeque arrayDeque = arrayDequeArr3[i56];
            while (arrayDeque.size() > i5 && !((LazyStaggeredGridMeasuredItem) arrayDeque.first()).getIsVisible()) {
                LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem = (LazyStaggeredGridMeasuredItem) arrayDeque.removeFirst();
                int[] gaps3 = lazyStaggeredGridMeasuredItem.getSpan() != i5 ? lazyStaggeredGridMeasureContext.getLaneInfo().getGaps(lazyStaggeredGridMeasuredItem.getIndex()) : null;
                iArrCopyOf2[i56] = iArrCopyOf2[i56] - (lazyStaggeredGridMeasuredItem.getSizeWithSpacings() + (gaps3 == null ? 0 : gaps3[i56]));
                i5 = 1;
            }
            LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem2 = (LazyStaggeredGridMeasuredItem) arrayDeque.firstOrNull();
            iArr13[i56] = lazyStaggeredGridMeasuredItem2 != null ? lazyStaggeredGridMeasuredItem2.getIndex() : -1;
            i56++;
            i5 = 1;
        }
        int length5 = iArrCopyOf3.length;
        int i57 = 0;
        while (true) {
            if (i57 >= length5) {
                break;
            }
            if (iArrCopyOf3[i57] == i4 - 1) {
                offsetBy(iArr11, -lazyStaggeredGridMeasureContext.getMainAxisSpacing());
                break;
            }
            i57++;
        }
        int i58 = 0;
        while (true) {
            if (i58 >= length4) {
                int mainAxisAvailableSize = lazyStaggeredGridMeasureContext.getMainAxisAvailableSize() - iArr11[indexOfMaxValue(iArr11)];
                offsetBy(iArrCopyOf2, -mainAxisAvailableSize);
                offsetBy(iArr11, mainAxisAvailableSize);
                boolean z13 = false;
                loop25: while (true) {
                    int length6 = iArrCopyOf2.length;
                    int i59 = 0;
                    while (true) {
                        if (i59 >= length6) {
                            lazyStaggeredGridMeasureContext2 = lazyStaggeredGridMeasureContext;
                            iArr3 = iArr13;
                            break loop25;
                        }
                        if (iArrCopyOf2[i59] < lazyStaggeredGridMeasureContext.getBeforeContentPadding()) {
                            break;
                        }
                        i59++;
                        length4 = length4;
                        iArr13 = iArr13;
                    }
                    mainAxisAvailableSize = i10;
                    z13 = z2;
                    iCoerceAtLeast = i12;
                    length4 = i11;
                    i4 = i13;
                    iArrCopyOf3 = iArr6;
                    iArr13 = iArr5;
                }
                int i60 = mainAxisAvailableSize;
                iArr4 = iArrCopyOf3;
                i6 = length4;
                i7 = iCoerceAtLeast;
                i8 = i4;
                if (z13 && z) {
                    lazyStaggeredGridMeasureContext2.getLaneInfo().reset();
                    return measure(lazyStaggeredGridMeasureContext2, i45, iArr3, iArrCopyOf2, false);
                }
                i9 = i45 + i60;
                list = null;
                int i61 = iArrCopyOf2[indexOfMinValue$default(iArrCopyOf2, 0, 1, null)];
                if (i61 < 0) {
                    i9 += i61;
                    offsetBy(iArr11, i61);
                    offsetBy(iArrCopyOf2, -i61);
                }
            } else {
                if (iArr11[i58] >= lazyStaggeredGridMeasureContext.getMainAxisAvailableSize()) {
                    lazyStaggeredGridMeasureContext2 = lazyStaggeredGridMeasureContext;
                    i9 = i45;
                    iArr4 = iArrCopyOf3;
                    i6 = length4;
                    i7 = iCoerceAtLeast;
                    iArr3 = iArr13;
                    list = null;
                    i8 = i4;
                    break;
                }
                i58++;
            }
        }
        float scrollToBeConsumed = (MathKt.getSign(MathKt.roundToInt(lazyStaggeredGridMeasureContext2.getState().getScrollToBeConsumed())) != MathKt.getSign(i9) || Math.abs(MathKt.roundToInt(lazyStaggeredGridMeasureContext2.getState().getScrollToBeConsumed())) < Math.abs(i9)) ? lazyStaggeredGridMeasureContext2.getState().getScrollToBeConsumed() : i9;
        int[] iArrCopyOf4 = Arrays.copyOf(iArrCopyOf2, iArrCopyOf2.length);
        Intrinsics.checkNotNullExpressionValue(iArrCopyOf4, str);
        int length7 = iArrCopyOf4.length;
        for (int i62 = 0; i62 < length7; i62++) {
            iArrCopyOf4[i62] = -iArrCopyOf4[i62];
        }
        if (lazyStaggeredGridMeasureContext2.getBeforeContentPadding() > lazyStaggeredGridMeasureContext2.getMainAxisSpacing()) {
            for (int i63 = 0; i63 < laneCount; i63++) {
                ArrayDeque arrayDeque2 = arrayDequeArr3[i63];
                int size = arrayDeque2.size();
                int i64 = 0;
                while (i64 < size) {
                    LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItem3 = (LazyStaggeredGridMeasuredItem) arrayDeque2.get(i64);
                    int[] gaps4 = lazyStaggeredGridMeasureContext2.getLaneInfo().getGaps(lazyStaggeredGridMeasuredItem3.getIndex());
                    int sizeWithSpacings2 = lazyStaggeredGridMeasuredItem3.getSizeWithSpacings() + (gaps4 == null ? 0 : gaps4[i63]);
                    if (i64 == CollectionsKt.getLastIndex(arrayDeque2) || (i17 = iArrCopyOf2[i63]) == 0 || i17 < sizeWithSpacings2) {
                        break;
                    }
                    iArrCopyOf2[i63] = i17 - sizeWithSpacings2;
                    i64++;
                    iArr3[i63] = ((LazyStaggeredGridMeasuredItem) arrayDeque2.get(i64)).getIndex();
                }
            }
        }
        int beforeContentPadding = lazyStaggeredGridMeasureContext2.getBeforeContentPadding() + lazyStaggeredGridMeasureContext2.getAfterContentPadding();
        int iM4326getMaxWidthimpl = lazyStaggeredGridMeasureContext2.getIsVertical() ? Constraints.m4326getMaxWidthimpl(lazyStaggeredGridMeasureContext2.getConstraints()) : ConstraintsKt.m4340constrainWidthK40F9xA(lazyStaggeredGridMeasureContext2.getConstraints(), ArraysKt.maxOrThrow(iArr11) + beforeContentPadding);
        int iM4339constrainHeightK40F9xA = lazyStaggeredGridMeasureContext2.getIsVertical() ? ConstraintsKt.m4339constrainHeightK40F9xA(lazyStaggeredGridMeasureContext2.getConstraints(), ArraysKt.maxOrThrow(iArr11) + beforeContentPadding) : Constraints.m4325getMaxHeightimpl(lazyStaggeredGridMeasureContext2.getConstraints());
        int iMin = (Math.min(lazyStaggeredGridMeasureContext2.getIsVertical() ? iM4339constrainHeightK40F9xA : iM4326getMaxWidthimpl, lazyStaggeredGridMeasureContext2.getMainAxisAvailableSize()) - lazyStaggeredGridMeasureContext2.getBeforeContentPadding()) + lazyStaggeredGridMeasureContext2.getAfterContentPadding();
        int i65 = iArrCopyOf4[0];
        List<Integer> pinnedItems = lazyStaggeredGridMeasureContext2.getPinnedItems();
        int size2 = pinnedItems.size() - 1;
        if (size2 >= 0) {
            int i66 = size2;
            int sizeWithSpacings3 = i65;
            listEmptyList = list;
            while (true) {
                int i67 = i66 - 1;
                int iIntValue = pinnedItems.get(i66).intValue();
                int lane = lazyStaggeredGridMeasureContext2.getLaneInfo().getLane(iIntValue);
                if (lane == -2 || lane == -1) {
                    for (int i68 : iArr3) {
                        if (!(i68 > iIntValue)) {
                            z7 = false;
                            break;
                        }
                    }
                    z7 = true;
                } else {
                    if (iArr3[lane] <= iIntValue) {
                        z7 = false;
                        break;
                    }
                    z7 = true;
                }
                if (z7) {
                    List list4 = listEmptyList;
                    iArr7 = iArr3;
                    long jM751getSpanRangelOCCd4c4 = lazyStaggeredGridMeasureContext2.m751getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext2.getItemProvider(), iIntValue, 0);
                    List arrayList = list4 == null ? new ArrayList() : list4;
                    LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM759getAndMeasurejy6DScQ4 = lazyStaggeredGridMeasureContext2.getMeasuredItemProvider().m759getAndMeasurejy6DScQ(iIntValue, jM751getSpanRangelOCCd4c4);
                    sizeWithSpacings3 -= lazyStaggeredGridMeasuredItemM759getAndMeasurejy6DScQ4.getSizeWithSpacings();
                    lazyStaggeredGridMeasuredItemM759getAndMeasurejy6DScQ4.position(sizeWithSpacings3, 0, iMin);
                    arrayList.add(lazyStaggeredGridMeasuredItemM759getAndMeasurejy6DScQ4);
                    listEmptyList = arrayList;
                } else {
                    iArr7 = iArr3;
                }
                if (i67 < 0) {
                    break;
                }
                i66 = i67;
                iArr3 = iArr7;
            }
        } else {
            iArr7 = iArr3;
            listEmptyList = null;
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        int[] iArr16 = iArr7;
        List<LazyStaggeredGridMeasuredItem> listCalculateVisibleItems = calculateVisibleItems(lazyStaggeredGridMeasureContext2, arrayDequeArr3, iArrCopyOf4, iMin);
        int sizeWithSpacings4 = iArrCopyOf4[0];
        List<Integer> pinnedItems2 = lazyStaggeredGridMeasureContext2.getPinnedItems();
        int size3 = pinnedItems2.size();
        int i69 = 0;
        List listEmptyList2 = null;
        while (i69 < size3) {
            int iIntValue2 = pinnedItems2.get(i69).intValue();
            int i70 = i8;
            if (iIntValue2 >= i70) {
                list2 = listEmptyList;
                list3 = pinnedItems2;
            } else {
                int lane2 = lazyStaggeredGridMeasureContext2.getLaneInfo().getLane(iIntValue2);
                list2 = listEmptyList;
                if (lane2 == -2 || lane2 == -1) {
                    iArr8 = iArr4;
                    int length8 = iArr8.length;
                    list3 = pinnedItems2;
                    int i71 = 0;
                    while (i71 < length8) {
                        int i72 = length8;
                        if (!(iArr8[i71] < iIntValue2)) {
                            z6 = false;
                            break;
                        }
                        i71++;
                        length8 = i72;
                    }
                } else {
                    list3 = pinnedItems2;
                    if (iArr4[lane2] < iIntValue2) {
                        iArr8 = iArr4;
                    }
                }
                z6 = true;
                if (z6) {
                    i14 = size3;
                    i15 = i69;
                    i16 = i7;
                } else {
                    i15 = i69;
                    i16 = i7;
                    long jM751getSpanRangelOCCd4c5 = lazyStaggeredGridMeasureContext2.m751getSpanRangelOCCd4c(lazyStaggeredGridMeasureContext2.getItemProvider(), iIntValue2, 0);
                    if (listEmptyList2 == null) {
                        listEmptyList2 = new ArrayList();
                    }
                    i14 = size3;
                    List list5 = listEmptyList2;
                    LazyStaggeredGridMeasuredItem lazyStaggeredGridMeasuredItemM759getAndMeasurejy6DScQ5 = lazyStaggeredGridMeasureContext2.getMeasuredItemProvider().m759getAndMeasurejy6DScQ(iIntValue2, jM751getSpanRangelOCCd4c5);
                    lazyStaggeredGridMeasuredItemM759getAndMeasurejy6DScQ5.position(sizeWithSpacings4, 0, iMin);
                    sizeWithSpacings4 += lazyStaggeredGridMeasuredItemM759getAndMeasurejy6DScQ5.getSizeWithSpacings();
                    list5.add(lazyStaggeredGridMeasuredItemM759getAndMeasurejy6DScQ5);
                    listEmptyList2 = list5;
                }
                i69 = i15 + 1;
                listEmptyList = list2;
                pinnedItems2 = list3;
                size3 = i14;
                iArr4 = iArr8;
                i8 = i70;
                i7 = i16;
            }
            iArr8 = iArr4;
            z6 = false;
            if (z6) {
            }
            i69 = i15 + 1;
            listEmptyList = list2;
            pinnedItems2 = list3;
            size3 = i14;
            iArr4 = iArr8;
            i8 = i70;
            i7 = i16;
        }
        List list6 = listEmptyList;
        int i73 = i7;
        int i74 = i8;
        int[] iArr17 = iArr4;
        if (listEmptyList2 == null) {
            listEmptyList2 = CollectionsKt.emptyList();
        }
        final ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(list6);
        arrayList2.addAll(listCalculateVisibleItems);
        arrayList2.addAll(listEmptyList2);
        lazyStaggeredGridMeasureContext2.getState().getPlacementAnimator().onMeasured((int) scrollToBeConsumed, iM4326getMaxWidthimpl, iM4339constrainHeightK40F9xA, arrayList2, lazyStaggeredGridMeasureContext2.getMeasuredItemProvider(), lazyStaggeredGridMeasureContext2.getIsVertical(), lazyStaggeredGridMeasureContext2.getLaneCount(), lazyStaggeredGridMeasureContext2.getCoroutineScope());
        int i75 = i6;
        int i76 = 0;
        while (true) {
            if (i76 >= i75) {
                z3 = false;
                break;
            }
            if (iArr11[i76] > lazyStaggeredGridMeasureContext2.getMainAxisAvailableSize()) {
                z3 = true;
                break;
            }
            i76++;
        }
        if (!z3) {
            int length9 = iArr17.length;
            int i77 = 0;
            while (true) {
                if (i77 >= length9) {
                    z5 = true;
                    break;
                }
                if (!(iArr17[i77] < i74 + (-1))) {
                    z5 = false;
                    break;
                }
                i77++;
            }
            z4 = z5;
        }
        return new LazyStaggeredGridMeasureResult(iArr16, iArrCopyOf2, scrollToBeConsumed, MeasureScope.layout$default(measureScope, iM4326getMaxWidthimpl, iM4339constrainHeightK40F9xA, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureKt$measure$1$29
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Placeable.PlacementScope placementScope) {
                invoke2(placementScope);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull Placeable.PlacementScope placementScope) {
                List<LazyStaggeredGridMeasuredItem> list7 = arrayList2;
                LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext4 = lazyStaggeredGridMeasureContext2;
                int size4 = list7.size();
                for (int i78 = 0; i78 < size4; i78++) {
                    list7.get(i78).place(placementScope, lazyStaggeredGridMeasureContext4);
                }
                ObservableScopeInvalidator.m722attachToScopeimpl(lazyStaggeredGridMeasureContext2.getState().m762getPlacementScopeInvalidatorzYiylxw$foundation_release());
            }
        }, 4, null), z4, lazyStaggeredGridMeasureContext2.getIsVertical(), z12, i74, listCalculateVisibleItems, IntSizeKt.IntSize(iM4326getMaxWidthimpl, iM4339constrainHeightK40F9xA), i43, i73, lazyStaggeredGridMeasureContext2.getBeforeContentPadding(), lazyStaggeredGridMeasureContext2.getAfterContentPadding(), lazyStaggeredGridMeasureContext2.getMainAxisSpacing(), null);
    }

    private static final boolean measure$lambda$38$hasSpaceBeforeFirst(int[] iArr, int[] iArr2, LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext) {
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            int i2 = iArr[i];
            if (iArr2[i] < Math.max(-lazyStaggeredGridMeasureContext.getMainAxisSpacing(), 0) && i2 > 0) {
                return true;
            }
        }
        return false;
    }

    private static final boolean measure$lambda$38$misalignedStart(int[] iArr, LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext, int[] iArr2, int i) {
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (findPreviousItemIndex(lazyStaggeredGridMeasureContext, iArr[i2], i2) == -1 && iArr2[i2] != iArr2[i]) {
                return true;
            }
        }
        int length2 = iArr.length;
        for (int i3 = 0; i3 < length2; i3++) {
            if (findPreviousItemIndex(lazyStaggeredGridMeasureContext, iArr[i3], i3) != -1 && iArr2[i3] >= iArr2[i]) {
                return true;
            }
        }
        int lane = lazyStaggeredGridMeasureContext.getLaneInfo().getLane(0);
        return (lane == 0 || lane == -1 || lane == -2) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @ExperimentalFoundationApi
    @NotNull
    /* renamed from: measureStaggeredGrid-sdzDtKU, reason: not valid java name */
    public static final LazyStaggeredGridMeasureResult m755measureStaggeredGridsdzDtKU(@NotNull LazyLayoutMeasureScope lazyLayoutMeasureScope, @NotNull LazyStaggeredGridState lazyStaggeredGridState, @NotNull List<Integer> list, @NotNull LazyStaggeredGridItemProvider lazyStaggeredGridItemProvider, @NotNull LazyStaggeredGridSlots lazyStaggeredGridSlots, long j, boolean z, boolean z2, long j2, int i, int i2, int i3, int i4, @NotNull CoroutineScope coroutineScope) {
        T t;
        int iM754maxInRangejy6DScQ;
        T t2;
        LazyStaggeredGridMeasureContext lazyStaggeredGridMeasureContext = new LazyStaggeredGridMeasureContext(lazyStaggeredGridState, list, lazyStaggeredGridItemProvider, lazyStaggeredGridSlots, j, z, lazyLayoutMeasureScope, i, j2, i3, i4, z2, i2, coroutineScope, null);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        Snapshot snapshotCreateNonObservableSnapshot = Snapshot.INSTANCE.createNonObservableSnapshot();
        try {
            Snapshot snapshotMakeCurrent = snapshotCreateNonObservableSnapshot.makeCurrent();
            try {
                int[] iArrUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release = lazyStaggeredGridState.updateScrollPositionIfTheFirstItemWasMoved$foundation_release(lazyStaggeredGridItemProvider, lazyStaggeredGridState.getScrollPosition().getIndices());
                int[] scrollOffsets = lazyStaggeredGridState.getScrollPosition().getScrollOffsets();
                if (iArrUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release.length == lazyStaggeredGridMeasureContext.getLaneCount()) {
                    t = iArrUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release;
                } else {
                    lazyStaggeredGridMeasureContext.getLaneInfo().reset();
                    int laneCount = lazyStaggeredGridMeasureContext.getLaneCount();
                    int[] iArr = new int[laneCount];
                    int i5 = 0;
                    while (i5 < laneCount) {
                        if (i5 >= iArrUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release.length || (iM754maxInRangejy6DScQ = iArrUpdateScrollPositionIfTheFirstItemWasMoved$foundation_release[i5]) == -1) {
                            iM754maxInRangejy6DScQ = i5 == 0 ? 0 : m754maxInRangejy6DScQ(iArr, SpanRange.m764constructorimpl(0, i5)) + 1;
                        }
                        iArr[i5] = iM754maxInRangejy6DScQ;
                        lazyStaggeredGridMeasureContext.getLaneInfo().setLane(iArr[i5], i5);
                        i5++;
                    }
                    t = iArr;
                }
                objectRef.element = t;
                if (scrollOffsets.length == lazyStaggeredGridMeasureContext.getLaneCount()) {
                    t2 = scrollOffsets;
                } else {
                    int laneCount2 = lazyStaggeredGridMeasureContext.getLaneCount();
                    int[] iArr2 = new int[laneCount2];
                    int i6 = 0;
                    while (i6 < laneCount2) {
                        iArr2[i6] = i6 < scrollOffsets.length ? scrollOffsets[i6] : i6 == 0 ? 0 : iArr2[i6 - 1];
                        i6++;
                    }
                    t2 = iArr2;
                }
                objectRef2.element = t2;
                Unit unit = Unit.INSTANCE;
                snapshotCreateNonObservableSnapshot.restoreCurrent(snapshotMakeCurrent);
                snapshotCreateNonObservableSnapshot.dispose();
                return measure(lazyStaggeredGridMeasureContext, MathKt.roundToInt(lazyStaggeredGridState.getScrollToBeConsumed()), (int[]) objectRef.element, (int[]) objectRef2.element, true);
            } catch (Throwable th) {
                snapshotCreateNonObservableSnapshot.restoreCurrent(snapshotMakeCurrent);
                throw th;
            }
        } catch (Throwable th2) {
            snapshotCreateNonObservableSnapshot.dispose();
            throw th2;
        }
    }

    private static final void offsetBy(int[] iArr, int i) {
        int length = iArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            iArr[i2] = iArr[i2] + i;
        }
    }

    private static final int[] transform(int[] iArr, Function1<? super Integer, Integer> function1) {
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            iArr[i] = function1.invoke(Integer.valueOf(iArr[i])).intValue();
        }
        return iArr;
    }

    @ExperimentalFoundationApi
    private static final <T> T withDebugLogging(LazyLayoutMeasureScope lazyLayoutMeasureScope, Function1<? super LazyLayoutMeasureScope, ? extends T> function1) {
        return function1.invoke(lazyLayoutMeasureScope);
    }
}

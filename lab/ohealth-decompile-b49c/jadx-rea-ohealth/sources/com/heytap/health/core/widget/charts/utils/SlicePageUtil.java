package com.heytap.health.core.widget.charts.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.github.mikephil.charting.charts.BarLineChartBase;
import com.github.mikephil.charting.data.ChartData;
import com.github.mikephil.charting.data.DataSet;
import com.github.mikephil.charting.data.Entry;
import com.heytap.health.core.widget.charts.listener.OnChartScrollListener;
import com.heytap.health.core.widget.charts.listener.SlicePageBaseChartListener;
import com.oplus.aiunit.vision.gua;
import com.oplus.aiunit.vision.iw8;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* loaded from: classes10.dex */
public class SlicePageUtil implements LifecycleEventObserver {
    public static final long CHART_DETAILS_SLEEP_START_TIME = 1546257600000L;
    public static final long CHART_DETAILS_START_TIME = 1546272000000L;
    private static String TAG = "SlicePageUtil";
    private BarLineChartBase chart;
    private EntryComparator comparator;
    private ChartData data;
    private List<DataSet> dataSetList;
    private List<Entry> fetchList;
    private CountDownLatch latch;
    private OnUpdateChartDataListener listener;
    private Handler mainHandler;
    private LifecycleOwner owner;
    private SliceHandler sliceHandler;
    private SliceThread sliceThread;
    private List<Entry> syncList;
    private DataSet tempDataSet;
    private List<Entry> tempSyncList;
    private CountDownLatch updateLatch;
    private float maxNumber = 0.0f;
    private float minNumber = 0.0f;
    private int pageNumber = 0;
    private float beforeNumber = 0.0f;
    private float afterNumber = 0.0f;
    private float currentNumber = 0.0f;
    private float loadNumber = 0;
    private float defaultLoadNumber = 0;
    private Object lock = new Object();
    private boolean quick = false;
    private boolean left = true;
    private boolean isNeedWholePage = true;
    private ExecutorService fixedThreadPool = iw8.e(TAG);

    public class AddTask implements Runnable {
        private boolean left;
        private List<Entry> values;

        public AddTask(boolean z, List<Entry> list) {
            this.values = list;
            this.left = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (SlicePageUtil.this.lock) {
                SlicePageUtil.this.addData(this.left, this.values);
                SlicePageUtil.this.updateLatch.countDown();
            }
        }
    }

    public class DeleteTask implements Runnable {
        private float first;
        private float last;
        private boolean left;

        public DeleteTask(boolean z, float f, float f2) {
            this.left = z;
            this.first = f;
            this.last = f2;
        }

        @Override // java.lang.Runnable
        public void run() {
            float f = this.first;
            float f2 = this.last;
            if (f < f2) {
                SlicePageUtil.this.removeData(this.left, f, f2);
            }
            SlicePageUtil.this.updateLatch.countDown();
        }
    }

    public class EntryComparator implements Comparator<Entry> {
        private EntryComparator() {
        }

        @Override // java.util.Comparator
        public int compare(Entry entry, Entry entry2) {
            if (entry.getX() > entry2.getX()) {
                return 1;
            }
            return entry.getX() < entry2.getX() ? -1 : 0;
        }
    }

    public interface OnUpdateChartDataListener {
        List<Entry> fetchData(float f, float f2);
    }

    public class SliceHandler extends Handler {
        public SliceHandler(@NonNull Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
        }
    }

    public class SliceThread extends Thread {
        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            Looper.prepare();
            SlicePageUtil.this.sliceHandler = SlicePageUtil.this.new SliceHandler(Looper.myLooper());
            Looper.loop();
        }

        private SliceThread() {
        }
    }

    public class UpdateTask implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            SlicePageUtil.this.updateChart();
        }

        private UpdateTask() {
        }
    }

    public SlicePageUtil(LifecycleOwner lifecycleOwner, BarLineChartBase barLineChartBase, float f) {
        this.comparator = new EntryComparator();
        this.sliceThread = new SliceThread();
        setChart(barLineChartBase);
        setMaxNumber(f);
        init(lifecycleOwner);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addData(boolean z, List<Entry> list) {
        if (list.size() > 0) {
            Log.i(TAG, "=== addData ===");
            Log.i(TAG, "add data size:" + list.size());
            List<Entry> listSynchronizedList = Collections.synchronizedList(this.tempDataSet.getValues());
            this.tempSyncList = listSynchronizedList;
            listSynchronizedList.addAll(0, list);
            Collections.sort(this.tempSyncList, this.comparator);
            Log.i(TAG, "after add data size:" + this.tempDataSet.getValues().size());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float[] checkNumber(float f, float f2) {
        float f3 = f2 + f;
        float f4 = this.minNumber;
        if (f < f4) {
            f = f4;
        }
        float f5 = this.maxNumber;
        if (f3 > f5) {
            f3 = f5;
        }
        if (f > f3) {
            f = f3;
        }
        return new float[]{f, f3};
    }

    private void getData(final boolean z, final boolean z2) {
        this.fixedThreadPool.execute(new Runnable() { // from class: com.heytap.health.core.widget.charts.utils.SlicePageUtil.2
            /* JADX WARN: Type inference failed for: r1v4, types: [com.github.mikephil.charting.data.ChartData] */
            @Override // java.lang.Runnable
            public void run() throws InterruptedException {
                if (SlicePageUtil.this.maxNumber != 0.0f) {
                    SlicePageUtil.this.latch = new CountDownLatch(1);
                    SlicePageUtil.this.updateLatch = new CountDownLatch(2);
                    SlicePageUtil slicePageUtil = SlicePageUtil.this;
                    slicePageUtil.tempDataSet = ((DataSet) slicePageUtil.chart.getData().getDataSetByIndex(0)).copy();
                    if (z2) {
                        float f = SlicePageUtil.this.defaultLoadNumber;
                        if (z) {
                            f = SlicePageUtil.this.defaultLoadNumber + SlicePageUtil.this.loadNumber;
                        }
                        if (SlicePageUtil.this.afterNumber != SlicePageUtil.this.maxNumber) {
                            float f2 = (f + SlicePageUtil.this.currentNumber) - SlicePageUtil.this.afterNumber;
                            SlicePageUtil slicePageUtil2 = SlicePageUtil.this;
                            float[] fArrCheckNumber = slicePageUtil2.checkNumber(slicePageUtil2.afterNumber + 1.0f, f2);
                            SlicePageUtil.this.afterNumber = fArrCheckNumber[1];
                            if (SlicePageUtil.this.isNeedWholePage) {
                                SlicePageUtil slicePageUtil3 = SlicePageUtil.this;
                                slicePageUtil3.afterNumber = slicePageUtil3.checkNumber(slicePageUtil3.getWholePageNumber(slicePageUtil3.afterNumber, false));
                            }
                            if (fArrCheckNumber.length != 2) {
                                return;
                            }
                            if (SlicePageUtil.this.listener != null) {
                                SlicePageUtil slicePageUtil4 = SlicePageUtil.this;
                                slicePageUtil4.fetchList = slicePageUtil4.listener.fetchData(fArrCheckNumber[0], SlicePageUtil.this.afterNumber);
                                Log.i(SlicePageUtil.TAG, "left fetchList size:" + SlicePageUtil.this.fetchList.size());
                            }
                            try {
                                SlicePageUtil.this.latch.await();
                            } catch (InterruptedException unused) {
                            }
                            SlicePageUtil.this.sliceHandler.sendMessage(Message.obtain());
                            SliceHandler sliceHandler = SlicePageUtil.this.sliceHandler;
                            SlicePageUtil slicePageUtil5 = SlicePageUtil.this;
                            sliceHandler.post(slicePageUtil5.new AddTask(true, slicePageUtil5.fetchList));
                            SlicePageUtil.this.updateLatch.countDown();
                        } else {
                            SlicePageUtil.this.updateLatch.countDown();
                        }
                    } else {
                        float f3 = SlicePageUtil.this.defaultLoadNumber;
                        if (z) {
                            f3 = SlicePageUtil.this.loadNumber + SlicePageUtil.this.defaultLoadNumber;
                        }
                        if (SlicePageUtil.this.beforeNumber != SlicePageUtil.this.minNumber) {
                            float f4 = (f3 + SlicePageUtil.this.beforeNumber) - SlicePageUtil.this.currentNumber;
                            SlicePageUtil slicePageUtil6 = SlicePageUtil.this;
                            float[] fArrCheckNumber2 = slicePageUtil6.checkNumber(slicePageUtil6.beforeNumber - f4, f4 - 1.0f);
                            SlicePageUtil.this.beforeNumber = fArrCheckNumber2[0];
                            if (SlicePageUtil.this.isNeedWholePage) {
                                SlicePageUtil slicePageUtil7 = SlicePageUtil.this;
                                slicePageUtil7.beforeNumber = slicePageUtil7.checkNumber(slicePageUtil7.getWholePageNumber(slicePageUtil7.beforeNumber, true));
                            }
                            if (fArrCheckNumber2.length != 2) {
                                return;
                            }
                            if (SlicePageUtil.this.listener != null) {
                                SlicePageUtil slicePageUtil8 = SlicePageUtil.this;
                                slicePageUtil8.fetchList = slicePageUtil8.listener.fetchData(SlicePageUtil.this.beforeNumber, fArrCheckNumber2[1]);
                                Log.i(SlicePageUtil.TAG, "right fetchList size:" + SlicePageUtil.this.fetchList.size());
                            }
                            try {
                                SlicePageUtil.this.latch.await();
                            } catch (InterruptedException unused2) {
                            }
                            SlicePageUtil.this.sliceHandler.sendMessage(Message.obtain());
                            SliceHandler sliceHandler2 = SlicePageUtil.this.sliceHandler;
                            SlicePageUtil slicePageUtil9 = SlicePageUtil.this;
                            sliceHandler2.post(slicePageUtil9.new AddTask(false, slicePageUtil9.fetchList));
                        } else {
                            SlicePageUtil.this.updateLatch.countDown();
                        }
                    }
                    if (z2) {
                        Log.i(SlicePageUtil.TAG, "left remove condition:" + (SlicePageUtil.this.currentNumber - SlicePageUtil.this.beforeNumber) + " > defaultLoadNumber:" + (SlicePageUtil.this.defaultLoadNumber + SlicePageUtil.this.loadNumber + (SlicePageUtil.this.pageNumber * 2)));
                    } else {
                        Log.i(SlicePageUtil.TAG, "right remove condition:" + (SlicePageUtil.this.afterNumber - SlicePageUtil.this.currentNumber) + " > defaultLoadNumber:" + (SlicePageUtil.this.defaultLoadNumber + SlicePageUtil.this.loadNumber + (SlicePageUtil.this.pageNumber * 2)));
                    }
                    if (z2 && SlicePageUtil.this.currentNumber - SlicePageUtil.this.beforeNumber > SlicePageUtil.this.defaultLoadNumber + SlicePageUtil.this.loadNumber + (SlicePageUtil.this.pageNumber * 2)) {
                        float f5 = (SlicePageUtil.this.currentNumber - SlicePageUtil.this.beforeNumber) - SlicePageUtil.this.defaultLoadNumber;
                        SlicePageUtil slicePageUtil10 = SlicePageUtil.this;
                        float[] fArrCheckNumber3 = slicePageUtil10.checkNumber(slicePageUtil10.beforeNumber, f5);
                        if (SlicePageUtil.this.tempDataSet.getEntryForIndex(0).getX() < fArrCheckNumber3[0] || SlicePageUtil.this.tempDataSet.getEntryForIndex(SlicePageUtil.this.tempDataSet.getEntryCount() - 1).getX() > fArrCheckNumber3[1]) {
                            Log.i(SlicePageUtil.TAG, "left deleteNum[0]:" + fArrCheckNumber3[0] + ",first Entry x:" + SlicePageUtil.this.tempDataSet.getEntryForIndex(0).getX() + "lastEntry:" + SlicePageUtil.this.tempDataSet.getEntryForIndex(SlicePageUtil.this.tempDataSet.getEntryCount() - 1).getX() + ",deleteNum[1]:" + fArrCheckNumber3[1]);
                            SlicePageUtil.this.beforeNumber = fArrCheckNumber3[1];
                            if (SlicePageUtil.this.isNeedWholePage) {
                                SlicePageUtil slicePageUtil11 = SlicePageUtil.this;
                                slicePageUtil11.beforeNumber = slicePageUtil11.checkNumber(slicePageUtil11.getWholePageNumber(slicePageUtil11.beforeNumber, true));
                            }
                            SliceHandler sliceHandler3 = SlicePageUtil.this.sliceHandler;
                            SlicePageUtil slicePageUtil12 = SlicePageUtil.this;
                            sliceHandler3.post(slicePageUtil12.new DeleteTask(true, fArrCheckNumber3[0], slicePageUtil12.beforeNumber));
                        } else {
                            SlicePageUtil.this.updateLatch.countDown();
                        }
                    } else if (z2 || SlicePageUtil.this.afterNumber - SlicePageUtil.this.currentNumber <= SlicePageUtil.this.defaultLoadNumber + SlicePageUtil.this.loadNumber + (SlicePageUtil.this.pageNumber * 2)) {
                        SlicePageUtil.this.updateLatch.countDown();
                    } else {
                        float f6 = (SlicePageUtil.this.afterNumber - SlicePageUtil.this.currentNumber) - SlicePageUtil.this.defaultLoadNumber;
                        SlicePageUtil slicePageUtil13 = SlicePageUtil.this;
                        float[] fArrCheckNumber4 = slicePageUtil13.checkNumber(slicePageUtil13.afterNumber - f6, f6);
                        if (SlicePageUtil.this.tempDataSet.getEntryForIndex(0).getX() < fArrCheckNumber4[0] || SlicePageUtil.this.tempDataSet.getEntryForIndex(SlicePageUtil.this.tempDataSet.getEntryCount() - 1).getX() > fArrCheckNumber4[1]) {
                            Log.i(SlicePageUtil.TAG, "right deleteNum[0]:" + fArrCheckNumber4[0] + ",first Entry x:" + SlicePageUtil.this.tempDataSet.getEntryForIndex(0).getX() + "lastEntry:" + SlicePageUtil.this.tempDataSet.getEntryForIndex(SlicePageUtil.this.tempDataSet.getEntryCount() - 1).getX() + ",deleteNum[1]:" + fArrCheckNumber4[1]);
                            SlicePageUtil.this.afterNumber = fArrCheckNumber4[0];
                            if (SlicePageUtil.this.isNeedWholePage) {
                                SlicePageUtil slicePageUtil14 = SlicePageUtil.this;
                                slicePageUtil14.afterNumber = slicePageUtil14.checkNumber(slicePageUtil14.getWholePageNumber(slicePageUtil14.afterNumber, false));
                            }
                            SliceHandler sliceHandler4 = SlicePageUtil.this.sliceHandler;
                            SlicePageUtil slicePageUtil15 = SlicePageUtil.this;
                            sliceHandler4.post(slicePageUtil15.new DeleteTask(false, slicePageUtil15.afterNumber, fArrCheckNumber4[1]));
                        } else {
                            SlicePageUtil.this.updateLatch.countDown();
                        }
                    }
                    try {
                        SlicePageUtil.this.updateLatch.await();
                        SlicePageUtil.this.mainHandler.post(new UpdateTask());
                    } catch (InterruptedException unused3) {
                    }
                    Log.i(SlicePageUtil.TAG, "=====after beforeNumber:" + SlicePageUtil.this.beforeNumber + ",currentNumber:" + SlicePageUtil.this.currentNumber + ",afterNumber:" + SlicePageUtil.this.afterNumber);
                    Log.i(SlicePageUtil.TAG, "============= getData end ============");
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float getWholePageNumber(float f, boolean z) {
        return (z ? (int) (f / this.pageNumber) : ((int) (f / this.pageNumber)) + 1) * this.pageNumber;
    }

    private void init(LifecycleOwner lifecycleOwner) {
        this.owner = lifecycleOwner;
        if (lifecycleOwner != null) {
            gua.b(lifecycleOwner.getLifecycle(), this);
        }
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.sliceThread.start();
    }

    private void initListener() {
        BarLineChartBase barLineChartBase = this.chart;
        if (barLineChartBase == null || !(barLineChartBase.getOnTouchListener() instanceof SlicePageBaseChartListener)) {
            return;
        }
        ((SlicePageBaseChartListener) this.chart.getOnTouchListener()).setOnChartScrollListener(new OnChartScrollListener() { // from class: com.heytap.health.core.widget.charts.utils.SlicePageUtil.1
            @Override // com.heytap.health.core.widget.charts.listener.OnChartScrollListener
            public void onChartScrollLeft(boolean z) {
                SlicePageUtil.this.doOnChartScrollLeft(z);
            }

            @Override // com.heytap.health.core.widget.charts.listener.OnChartScrollListener
            public void onChartScrollRight(boolean z) {
                SlicePageUtil.this.doOnChartScrollRight(z);
            }
        });
    }

    private void recycle() {
        SliceHandler sliceHandler = this.sliceHandler;
        if (sliceHandler != null) {
            sliceHandler.getLooper().quitSafely();
            this.sliceHandler = null;
        }
        this.chart = null;
    }

    private void removeData(List<Entry> list, float f, boolean z) {
        if (list.size() > 0) {
            Iterator<Entry> it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                Entry next = it.next();
                if (z && next.getX() <= f) {
                    it.remove();
                } else if (!z && next.getX() >= f) {
                    it.remove();
                }
                i++;
            }
            if (i == 0) {
                Log.i(TAG, "did not removeData!!");
                return;
            }
            Log.i(TAG, "remove " + i + " entry,after remove data values.size:" + list.size());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.github.mikephil.charting.data.ChartData] */
    public void updateChart() {
        if (this.chart == null) {
            return;
        }
        this.dataSetList.add(this.tempDataSet);
        this.dataSetList.remove(0);
        this.chart.getData().notifyDataChanged();
        this.chart.notifyDataSetChanged();
        this.chart.postInvalidate();
    }

    public void doOnChartScrollLeft(boolean z) {
        this.currentNumber = (int) this.chart.getLowestVisibleX();
        this.left = true;
        if (this.chart.getData() != 0) {
            if (z) {
                Log.i(TAG, "=====left quick currentNumber:" + this.currentNumber + ",beforeNumber:" + this.beforeNumber + ",afterNumber:" + this.afterNumber);
                String str = TAG;
                StringBuilder sb = new StringBuilder();
                sb.append("left quick:true condition:");
                sb.append(this.afterNumber - this.currentNumber);
                sb.append("< defaultLoadNumber:");
                sb.append(this.defaultLoadNumber);
                Log.i(str, sb.toString());
            } else {
                Log.i(TAG, "=====left currentNumber:" + this.currentNumber + ",beforeNumber:" + this.beforeNumber + ",afterNumber:" + this.afterNumber);
                String str2 = TAG;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("left quick:false condition:");
                sb2.append(this.afterNumber - this.currentNumber);
                sb2.append("< defaultLoadNumber/2:");
                sb2.append(this.defaultLoadNumber / 2.0f);
                Log.i(str2, sb2.toString());
            }
            if (z) {
                if (this.afterNumber - this.currentNumber < this.defaultLoadNumber) {
                    getData(true, true);
                }
            } else if (this.afterNumber - this.currentNumber < this.defaultLoadNumber / 2.0f) {
                getData(false, true);
            }
        }
    }

    public void doOnChartScrollRight(boolean z) {
        this.currentNumber = (int) this.chart.getLowestVisibleX();
        this.left = false;
        if (this.chart.getData() != 0) {
            if (z) {
                Log.i(TAG, "=====right quick currentNumber:" + this.currentNumber + ",beforeNumber:" + this.beforeNumber + ",afterNumber:" + this.afterNumber);
                String str = TAG;
                StringBuilder sb = new StringBuilder();
                sb.append("right quick:true condition:");
                sb.append(this.currentNumber - this.beforeNumber);
                sb.append("< defaultLoadNumber:");
                sb.append(this.defaultLoadNumber);
                Log.i(str, sb.toString());
            } else {
                Log.i(TAG, "=====right currentNumber:" + this.currentNumber + ",beforeNumber:" + this.beforeNumber + ",afterNumber:" + this.afterNumber);
                String str2 = TAG;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("right quick:false right condition:");
                sb2.append(this.currentNumber - this.beforeNumber);
                sb2.append("< defaultLoadNumber/2:");
                sb2.append(this.defaultLoadNumber / 2.0f);
                Log.i(str2, sb2.toString());
            }
            if (z) {
                if (this.currentNumber - this.beforeNumber < this.defaultLoadNumber) {
                    getData(true, false);
                }
            } else if (this.currentNumber - this.beforeNumber < this.defaultLoadNumber / 2.0f) {
                getData(false, false);
            }
        }
    }

    public BarLineChartBase getChart() {
        return this.chart;
    }

    public CountDownLatch getLatch() {
        return this.latch;
    }

    public float getMaxNumber() {
        return this.maxNumber;
    }

    public List<Entry> getSyncList() {
        return this.syncList;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(@NonNull LifecycleOwner lifecycleOwner, @NonNull Lifecycle.Event event) {
        LifecycleOwner lifecycleOwner2 = this.owner;
        if (lifecycleOwner2 != null && lifecycleOwner2.getLifecycle().getState() == Lifecycle.State.DESTROYED) {
            Log.i(TAG, "onStateChanged DESTROYED");
            recycle();
        }
    }

    public void setAfterNumber(float f) {
        this.afterNumber = f;
        Log.d(TAG, "afterNumber:" + f);
    }

    public void setBeforeNumber(float f) {
        this.beforeNumber = f;
    }

    public void setChart(BarLineChartBase barLineChartBase) {
        this.chart = barLineChartBase;
        if (barLineChartBase.getData() == 0) {
            Log.e(TAG, "chart data must not be null!!");
        } else {
            setData(barLineChartBase.getData());
        }
        initListener();
    }

    public void setData(ChartData chartData) {
        if (chartData != null) {
            this.data = chartData;
            DataSet dataSet = (DataSet) chartData.getDataSetByIndex(0);
            this.dataSetList = Collections.synchronizedList(chartData.getDataSets());
            if (dataSet.getEntryCount() > 0) {
                this.afterNumber = (int) dataSet.getEntryForIndex(dataSet.getEntryCount() - 1).getX();
                this.beforeNumber = (int) dataSet.getEntryForIndex(0).getX();
            } else {
                float f = this.minNumber;
                this.afterNumber = f;
                this.beforeNumber = f;
            }
        }
    }

    public void setListener(OnUpdateChartDataListener onUpdateChartDataListener) {
        this.listener = onUpdateChartDataListener;
    }

    public void setMaxNumber(float f) {
        this.maxNumber = f;
        Log.i(TAG, "===== minNumber:" + this.minNumber + ",maxNumber:" + f);
    }

    public void setMinNumber(float f) {
        this.minNumber = f;
    }

    public void setPageNumber(int i, int i2) {
        this.pageNumber = i;
        float f = i2 * i;
        this.defaultLoadNumber = f;
        this.loadNumber = f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float checkNumber(float f) {
        float f2 = this.minNumber;
        if (f < f2) {
            return f2;
        }
        float f3 = this.maxNumber;
        return f > f3 ? f3 : f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeData(boolean z, float f, float f2) {
        List<Entry> values = this.tempDataSet.getValues();
        Log.i(TAG, "before remove data size:" + values.size());
        if (values.size() > 0) {
            if (z) {
                removeData(values, f2, true);
            } else {
                removeData(values, f, false);
            }
        }
    }

    public SlicePageUtil(LifecycleOwner lifecycleOwner, BarLineChartBase barLineChartBase) {
        this.comparator = new EntryComparator();
        this.sliceThread = new SliceThread();
        setChart(barLineChartBase);
        init(lifecycleOwner);
    }

    public SlicePageUtil(LifecycleOwner lifecycleOwner) {
        this.comparator = new EntryComparator();
        this.sliceThread = new SliceThread();
        init(lifecycleOwner);
    }
}

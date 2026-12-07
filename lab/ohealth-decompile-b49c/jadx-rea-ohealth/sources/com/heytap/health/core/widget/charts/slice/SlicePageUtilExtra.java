package com.heytap.health.core.widget.charts.slice;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.github.mikephil.charting.charts.BarLineChartBase;
import com.github.mikephil.charting.data.DataSet;
import com.heytap.health.core.widget.charts.data.TimeUnit;
import com.heytap.health.core.widget.charts.listener.OnChartScrollListener;
import com.heytap.health.core.widget.charts.listener.SlicePageBaseChartListener;
import com.heytap.health.core.widget.charts.slice.data.data.Observer;
import com.heytap.health.core.widget.charts.slice.data.data.RetrievedSubject;
import com.heytap.health.core.widget.charts.slice.data.data.Subject;
import com.heytap.health.core.widget.charts.slice.data.dataHandler.ChartDataHandler;
import com.heytap.health.core.widget.charts.slice.data.dataHandler.DataHandler;
import com.heytap.health.core.widget.charts.slice.listener.OnChartBoundaryConfirmedListener;
import com.heytap.health.core.widget.charts.slice.listener.OnFetchDataListener;
import com.heytap.sporthealth.blib.Consistents;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.gua;
import com.oplus.aiunit.vision.iw8;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;

/* loaded from: classes10.dex */
public class SlicePageUtilExtra implements Observer, LifecycleEventObserver, OnChartBoundaryConfirmedListener {
    private static String TAG = "SlicePageUtilExtra";
    private BarLineChartBase chart;
    private float currentNumber;
    private DataHandler dataHandler;
    private CountDownLatch fetchDataLatch;
    private boolean isNeedWholePage;
    private int leaveNumberTimes;
    private OnFetchDataListener listener;
    private LifecycleOwner owner;
    private Subject retrievedSubject;
    private ExecutorService singleThread;
    private SliceParam sliceParam;
    private TimeUnit unit;
    private double xStart;

    public static class Builder {
        private BarLineChartBase chart;
        private DataHandler handler;
        private float maxNumber;
        private LifecycleOwner owner;
        private int pageNumber;
        private RetrievedSubject subject;
        private int times;
        private float minNumber = 0.0f;
        private float afterNumber = -1.0f;
        private float beforeNumber = -1.0f;
        private SliceParam param = new SliceParam();

        public Builder(LifecycleOwner lifecycleOwner, BarLineChartBase barLineChartBase, float f) {
            this.chart = barLineChartBase;
            this.owner = lifecycleOwner;
            this.maxNumber = f;
        }

        public SlicePageUtilExtra build() {
            return new SlicePageUtilExtra(this);
        }

        public Builder setAfterNumber(float f) {
            this.afterNumber = f;
            return this;
        }

        public Builder setBeforeNumber(float f) {
            this.beforeNumber = f;
            return this;
        }

        public Builder setDataHandler(DataHandler dataHandler) {
            this.handler = dataHandler;
            this.param = dataHandler.getSliceParam();
            return this;
        }

        public Builder setMinNumber(float f) {
            this.minNumber = f;
            return this;
        }

        public Builder setPageNumber(int i, int i2) {
            this.pageNumber = i;
            this.times = i2;
            return this;
        }

        public Builder setRetrievedSubject(RetrievedSubject retrievedSubject) {
            this.subject = retrievedSubject;
            return this;
        }
    }

    private void addLeftData(boolean z) throws InterruptedException {
        float fixedSaveNumber;
        float maxOfHoldingData;
        Log.i(TAG, "add left Data");
        if (this.sliceParam.toRightEnd()) {
            return;
        }
        if (z) {
            fixedSaveNumber = this.sliceParam.getFixedSaveNumberInQuick() + this.sliceParam.getCurrentNumber();
            maxOfHoldingData = this.sliceParam.getMaxOfHoldingData();
        } else {
            fixedSaveNumber = this.sliceParam.getFixedSaveNumber() + this.sliceParam.getCurrentNumber();
            maxOfHoldingData = this.sliceParam.getMaxOfHoldingData();
        }
        float[] fetchDataStartEndValue = getFetchDataStartEndValue(this.sliceParam.getMaxOfHoldingData() + 1.0f, fixedSaveNumber - maxOfHoldingData);
        f2b.c(TAG, "origin fetchNum:(" + fetchDataStartEndValue[0] + Consistents.CONTACT_DOS + fetchDataStartEndValue[1] + ")");
        if (this.isNeedWholePage) {
            fetchDataStartEndValue[1] = checkNumber(getWholePageNumber(fetchDataStartEndValue[1], false)) - 1.0f;
        }
        if (checkNumber(fetchDataStartEndValue[0], fetchDataStartEndValue[1])) {
            Log.i(TAG, "========left fetchNum: " + fetchDataStartEndValue[0] + Consistents.CONTACT_DOS + fetchDataStartEndValue[1] + "============");
            this.sliceParam.setMaxOfHoldingData(fetchDataStartEndValue[1]);
            if (fetchDataStartEndValue.length != 2) {
                return;
            }
            OnFetchDataListener onFetchDataListener = this.listener;
            if (onFetchDataListener != null) {
                onFetchDataListener.fetchData(fetchDataStartEndValue[0], this.sliceParam.getMaxOfHoldingData(), false);
            }
            try {
                this.fetchDataLatch.await();
                this.dataHandler.onFetchDataEventFinished(true, this.retrievedSubject.getData());
            } catch (InterruptedException unused) {
                Log.i(TAG, "addLeftData InterruptedException");
            }
        }
    }

    private void addRightData(boolean z) throws InterruptedException {
        float fixedSaveNumber;
        float currentNumber;
        if (this.sliceParam.toLeftEnd()) {
            return;
        }
        if (z) {
            fixedSaveNumber = this.sliceParam.getFixedSaveNumberInQuick() + this.sliceParam.getMinOfHoldingData();
            currentNumber = this.sliceParam.getCurrentNumber();
        } else {
            fixedSaveNumber = this.sliceParam.getFixedSaveNumber() + this.sliceParam.getMinOfHoldingData();
            currentNumber = this.sliceParam.getCurrentNumber();
        }
        float f = fixedSaveNumber - currentNumber;
        float[] fetchDataStartEndValue = getFetchDataStartEndValue(this.sliceParam.getMinOfHoldingData() - f, f - 1.0f);
        if (this.isNeedWholePage) {
            fetchDataStartEndValue[0] = checkNumber(getWholePageNumber(fetchDataStartEndValue[0], true));
        }
        if (checkNumber(fetchDataStartEndValue[0], fetchDataStartEndValue[1])) {
            Log.i(TAG, "========right fetchNum: " + fetchDataStartEndValue[0] + Consistents.CONTACT_DOS + fetchDataStartEndValue[1] + "============");
            this.sliceParam.setMinOfHoldingData(fetchDataStartEndValue[0]);
            if (fetchDataStartEndValue.length != 2) {
                return;
            }
            OnFetchDataListener onFetchDataListener = this.listener;
            if (onFetchDataListener != null) {
                onFetchDataListener.fetchData(fetchDataStartEndValue[0], fetchDataStartEndValue[1], true);
            }
            try {
                this.fetchDataLatch.await();
                this.dataHandler.onFetchDataEventFinished(false, this.retrievedSubject.getData());
            } catch (InterruptedException unused) {
                Log.i(TAG, "addRightData InterruptedException");
            }
        }
    }

    private boolean checkNumber(float f, float f2) {
        return this.sliceParam.checkValueValid(f) && this.sliceParam.checkValueValid(f2) && f <= f2;
    }

    private void delLeftData(boolean z) {
        if (this.sliceParam.getMinCurDataRange() > this.sliceParam.getFixedSaveNumber() + (this.sliceParam.getPageNumber() * this.leaveNumberTimes)) {
            f2b.c(TAG, "===  delLeftData  ===");
            float[] fetchDataStartEndValue = getFetchDataStartEndValue(this.sliceParam.getMinOfHoldingData(), this.sliceParam.getMinCurDataRange() - this.sliceParam.getFixedSaveNumber());
            if (this.isNeedWholePage) {
                fetchDataStartEndValue[1] = checkNumber(getWholePageNumber(fetchDataStartEndValue[1], true) - 1.0f);
            }
            f2b.o(TAG, "left deleteNum[0]:" + fetchDataStartEndValue[0] + ",deleteNum[1]:" + fetchDataStartEndValue[1]);
            this.sliceParam.setMinOfHoldingData(fetchDataStartEndValue[1] + 1.0f);
            this.dataHandler.onAddDataEventFinished(true, fetchDataStartEndValue);
        }
    }

    private void delRightData(boolean z) {
        f2b.o(TAG, "delRightData");
        if (this.sliceParam.getCurMaxDataRange() > this.sliceParam.getFixedSaveNumber() + (this.sliceParam.getPageNumber() * this.leaveNumberTimes)) {
            float curMaxDataRange = this.sliceParam.getCurMaxDataRange() - this.sliceParam.getFixedSaveNumber();
            float[] fetchDataStartEndValue = getFetchDataStartEndValue(this.sliceParam.getMaxOfHoldingData() - curMaxDataRange, curMaxDataRange);
            if (this.isNeedWholePage) {
                fetchDataStartEndValue[0] = checkNumber(getWholePageNumber(fetchDataStartEndValue[0], false));
            }
            f2b.o(TAG, "right deleteNum[0]:" + fetchDataStartEndValue[0] + ",deleteNum[1]:" + fetchDataStartEndValue[1]);
            this.sliceParam.setMaxOfHoldingData(fetchDataStartEndValue[0] - 1.0f);
            this.dataHandler.onAddDataEventFinished(false, fetchDataStartEndValue);
        }
    }

    private float[] getFetchDataStartEndValue(float f, float f2) {
        float f3 = f2 + f;
        float fMax = Math.max(f, this.sliceParam.getMinOfWholeData());
        float fMin = Math.min(f3, this.sliceParam.getMaxOfWholeData());
        if (fMax > fMin) {
            fMax = fMin;
        }
        return new float[]{fMax, fMin};
    }

    private void getFirstPatchData() {
        if (this.retrievedSubject == null || this.dataHandler == null || this.sliceParam.getMaxOfHoldingData() == 0.0f || this.sliceParam.getPageNumber() == 0.0f) {
            return;
        }
        getData(false, false);
    }

    private float getWholePageNumber(float f, boolean z) {
        return (z ? (int) (f / this.sliceParam.getPageNumber()) : ((int) (f / this.sliceParam.getPageNumber())) + 1) * this.sliceParam.getPageNumber();
    }

    private void init(LifecycleOwner lifecycleOwner) {
        this.owner = lifecycleOwner;
        if (lifecycleOwner != null) {
            gua.b(lifecycleOwner.getLifecycle(), this);
        }
    }

    private void initListener() {
        BarLineChartBase barLineChartBase = this.chart;
        if (barLineChartBase == null || !(barLineChartBase.getOnTouchListener() instanceof SlicePageBaseChartListener)) {
            return;
        }
        ((SlicePageBaseChartListener) this.chart.getOnTouchListener()).setOnChartScrollListener(new OnChartScrollListener() { // from class: com.heytap.health.core.widget.charts.slice.SlicePageUtilExtra.1
            @Override // com.heytap.health.core.widget.charts.listener.OnChartScrollListener
            public void onChartScrollLeft(boolean z) {
                SlicePageUtilExtra.this.doOnChartScrollLeft(z);
            }

            @Override // com.heytap.health.core.widget.charts.listener.OnChartScrollListener
            public void onChartScrollRight(boolean z) {
                SlicePageUtilExtra.this.doOnChartScrollRight(z);
            }
        });
    }

    private boolean judgeAddCondition(boolean z, boolean z2) {
        if (z2) {
            if (z) {
                String str = TAG;
                StringBuilder sb = new StringBuilder();
                sb.append("满足左快加条件：");
                sb.append(this.sliceParam.getCurMaxDataRange() < this.sliceParam.getFixedSaveNumber());
                f2b.c(str, sb.toString());
                return this.sliceParam.getCurMaxDataRange() < this.sliceParam.getFixedSaveNumber();
            }
            String str2 = TAG;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("满足左慢加条件：");
            sb2.append(this.sliceParam.getCurMaxDataRange() < this.sliceParam.getFixedSaveNumber() / 2.0f);
            f2b.c(str2, sb2.toString());
            return this.sliceParam.getCurMaxDataRange() < this.sliceParam.getFixedSaveNumber() / 2.0f;
        }
        if (z) {
            String str3 = TAG;
            StringBuilder sb3 = new StringBuilder();
            sb3.append("满足右快加条件：");
            sb3.append(this.sliceParam.getMinCurDataRange() < this.sliceParam.getFixedSaveNumber());
            f2b.c(str3, sb3.toString());
            return this.sliceParam.getMinCurDataRange() < this.sliceParam.getFixedSaveNumber();
        }
        String str4 = TAG;
        StringBuilder sb4 = new StringBuilder();
        sb4.append("满足右慢加条件：");
        sb4.append(this.sliceParam.getMinCurDataRange() < this.sliceParam.getFixedSaveNumber() / 2.0f);
        f2b.c(str4, sb4.toString());
        return this.sliceParam.getMinCurDataRange() < this.sliceParam.getFixedSaveNumber() / 2.0f;
    }

    private boolean judgeDelCondition(boolean z, boolean z2) {
        if (!z2) {
            Log.i(TAG, "getCurMaxDataRange:" + this.sliceParam.getCurMaxDataRange() + "> delCondition:" + (this.sliceParam.getFixedSaveNumber() + (this.sliceParam.getPageNumber() * this.leaveNumberTimes)));
            return this.sliceParam.getCurMaxDataRange() > this.sliceParam.getFixedSaveNumber() + (this.sliceParam.getPageNumber() * ((float) this.leaveNumberTimes));
        }
        Log.i(TAG, "getMinCurDataRange:" + this.sliceParam.getMinCurDataRange() + "> delCondition" + this.sliceParam.getFixedSaveNumberInQuick() + (this.sliceParam.getPageNumber() * this.leaveNumberTimes));
        return this.sliceParam.getMinCurDataRange() > this.sliceParam.getFixedSaveNumberInQuick() + (this.sliceParam.getPageNumber() * ((float) this.leaveNumberTimes));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getData$0(boolean z, boolean z2) throws ExecutionException, InterruptedException {
        this.dataHandler.init(this.chart);
        if (this.sliceParam.checkParamValid(1)) {
            this.fetchDataLatch = new CountDownLatch(1);
            if (judgeAddCondition(z, z2)) {
                if (z2) {
                    addLeftData(z);
                } else {
                    addRightData(z);
                }
            }
            if (judgeDelCondition(z, z2)) {
                if (z2) {
                    delLeftData(z);
                } else {
                    delRightData(z);
                }
            }
            this.dataHandler.waitAllTaskFinished();
            this.dataHandler.onDelDataEventFinished();
            this.dataHandler.waitAllTaskFinished();
        }
        Log.i(TAG, "after beforeNumber:" + this.sliceParam.getMinOfHoldingData() + ",currentNumber:" + this.sliceParam.getCurrentNumber() + "afterNumber:" + this.sliceParam.getMaxOfHoldingData());
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.github.mikephil.charting.data.ChartData] */
    private void setData() {
        DataSet dataSet = (DataSet) this.chart.getData().getDataSetByIndex(0);
        if ((this.sliceParam.getMaxOfHoldingData() == 0.0f || this.sliceParam.getMinOfHoldingData() == 0.0f) && dataSet.getEntryCount() > 0) {
            this.sliceParam.setMinOfHoldingData((int) dataSet.getEntryForIndex(0).getX());
            this.sliceParam.setMaxOfHoldingData((int) dataSet.getEntryForIndex(dataSet.getEntryCount() - 1).getX());
        }
        initListener();
    }

    public void doOnChartScrollLeft(boolean z) {
        float lowestVisibleX = (int) this.chart.getLowestVisibleX();
        this.currentNumber = lowestVisibleX;
        this.sliceParam.setCurrentNumber(lowestVisibleX);
        Log.i(TAG, "left beforeNumber:" + this.sliceParam.getMinOfHoldingData() + ",currentNumber:" + this.sliceParam.getCurrentNumber() + "afterNumber:" + this.sliceParam.getMaxOfHoldingData());
        String str = TAG;
        StringBuilder sb = new StringBuilder();
        sb.append("judgeAddCondition:");
        sb.append(judgeAddCondition(z, true));
        sb.append(",judgeDelCondition:");
        sb.append(judgeDelCondition(z, true));
        f2b.o(str, sb.toString());
        if (judgeAddCondition(z, true) || judgeDelCondition(z, true)) {
            getData(z, true);
        }
    }

    public void doOnChartScrollRight(boolean z) {
        float lowestVisibleX = (int) this.chart.getLowestVisibleX();
        this.currentNumber = lowestVisibleX;
        this.sliceParam.setCurrentNumber(lowestVisibleX);
        Log.i(TAG, "right beforeNumber:" + this.sliceParam.getMinOfHoldingData() + ",currentNumber:" + this.sliceParam.getCurrentNumber() + "afterNumber:" + this.sliceParam.getMaxOfHoldingData() + ",fixedSaveNumber:" + this.sliceParam.getFixedSaveNumber());
        String str = TAG;
        StringBuilder sb = new StringBuilder();
        sb.append("judgeAddCondition:");
        sb.append(judgeAddCondition(z, false));
        sb.append(",judgeDelCondition:");
        sb.append(judgeDelCondition(z, false));
        f2b.o(str, sb.toString());
        if (judgeAddCondition(z, false) || judgeDelCondition(z, false)) {
            getData(z, false);
        }
    }

    public BarLineChartBase getChart() {
        return this.chart;
    }

    public void getData(final boolean z, final boolean z2) {
        this.singleThread.execute(new Runnable() { // from class: com.oplus.aiunit.vision.mgj
            @Override // java.lang.Runnable
            public final void run() throws ExecutionException, InterruptedException {
                this.i.lambda$getData$0(z, z2);
            }
        });
    }

    public float getMaxNumber() {
        return this.sliceParam.getMaxOfWholeData();
    }

    public Subject getRetrievedSubject() {
        return this.retrievedSubject;
    }

    public SliceParam getSliceParam() {
        return this.sliceParam;
    }

    public void initParam(float f, float f2) {
        setMaxNumber(f);
        setBeforeNumber(f2);
        setCurrentNumber(f2);
        setAfterNumber(f2);
    }

    @Override // com.heytap.health.core.widget.charts.slice.data.data.Observer
    public void notifyDataRetrieved() {
        Log.i(TAG, "notify Data retrieved");
        CountDownLatch countDownLatch = this.fetchDataLatch;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    @Override // com.heytap.health.core.widget.charts.slice.listener.OnChartBoundaryConfirmedListener
    public void onChartBoundaryConfirmed() {
        Log.i(TAG, "onChartBoundaryConfirmed");
        getFirstPatchData();
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(@NonNull LifecycleOwner lifecycleOwner, @NonNull Lifecycle.Event event) {
        LifecycleOwner lifecycleOwner2 = this.owner;
        if (lifecycleOwner2 != null && lifecycleOwner2.getLifecycle().getState() == Lifecycle.State.DESTROYED) {
            Log.i(TAG, "onStateChanged DESTROYED");
            this.dataHandler.onDestroy();
            this.retrievedSubject.onDestroy();
        }
    }

    public void setAfterNumber(float f) {
        this.sliceParam.setMaxOfHoldingData(f);
    }

    public void setBeforeNumber(float f) {
        this.sliceParam.setMinOfHoldingData(f);
    }

    public void setChart(BarLineChartBase barLineChartBase) {
        this.chart = barLineChartBase;
        if (barLineChartBase == null) {
            f2b.g(TAG, "chart must not be null!");
        } else if (barLineChartBase.getData() == 0) {
            Log.e(TAG, "chart data must not be null!!");
        } else {
            setData();
            initListener();
        }
    }

    public void setCurrentNumber(float f) {
        this.sliceParam.setCurrentNumber((int) f);
    }

    public void setDataHandler(DataHandler dataHandler) {
        this.dataHandler = dataHandler;
    }

    public void setListener(OnFetchDataListener onFetchDataListener) {
        this.listener = onFetchDataListener;
    }

    public void setMaxNumber(float f) {
        this.sliceParam.setMaxOfWholeData(f);
        Log.i(TAG, "===== minNumber:" + this.sliceParam.getMinOfWholeData() + ",maxNumber:" + this.sliceParam.getMaxOfWholeData());
    }

    public void setMinNumber(float f) {
        this.sliceParam.setMinOfHoldingData(f);
    }

    public void setNeedWholePage(boolean z) {
        this.isNeedWholePage = z;
    }

    public void setPageNumber(int i, int i2) {
        this.sliceParam.setPageNumber(i);
        this.sliceParam.setFixedSaveNumber(i2 * i);
        this.sliceParam.setFixedSaveNumberInQuick(r4 * 2);
    }

    public void setRetrievedSubject(Subject subject) {
        this.retrievedSubject = subject;
    }

    private SlicePageUtilExtra(Builder builder) {
        this.currentNumber = 0.0f;
        this.singleThread = iw8.e(TAG);
        this.isNeedWholePage = true;
        this.leaveNumberTimes = 5;
        init(builder.owner);
        this.sliceParam = builder.param;
        setMaxNumber(builder.maxNumber);
        setMinNumber(builder.minNumber);
        setPageNumber(builder.pageNumber, builder.times);
        setChart(builder.chart);
        if (builder.beforeNumber != -1.0f) {
            setBeforeNumber(builder.beforeNumber);
        }
        if (builder.afterNumber != -1.0f) {
            setAfterNumber(builder.afterNumber);
        }
        if (builder.handler == null) {
            builder.handler = new ChartDataHandler(this.sliceParam);
        }
        setDataHandler(builder.handler);
        if (builder.subject == null) {
            builder.subject = new RetrievedSubject();
        }
        builder.subject.registerObserver(this);
        setRetrievedSubject(builder.subject);
    }

    private float checkNumber(float f) {
        return f < this.sliceParam.getMinOfWholeData() ? this.sliceParam.getMinOfWholeData() : f > this.sliceParam.getMaxOfWholeData() ? this.sliceParam.getMaxOfWholeData() : f;
    }

    public void setPageNumber(int i, int i2, int i3) {
        this.sliceParam.setPageNumber(i);
        this.sliceParam.setFixedSaveNumber(i2 * i);
        SliceParam sliceParam = this.sliceParam;
        sliceParam.setFixedSaveNumberInQuick(sliceParam.getFixedSaveNumber() * i3);
    }

    public void initParam(float f) {
        setMaxNumber(f);
        setBeforeNumber(f);
        setCurrentNumber(f);
        setAfterNumber(f);
    }
}

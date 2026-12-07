package com.heytap.sports.record.vbean;

import android.annotation.SuppressLint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.text.format.DateUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.heytap.databaseengine.model.SportRecord;
import com.heytap.health.core.widget.charts.data.TimeStampedData;
import com.heytap.health.sport.R$color;
import com.heytap.health.sport.R$layout;
import com.heytap.health.sport.R$string;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.holder.JViewHolder;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import com.heytap.sporthealth.blib.weiget.jlayout.MultiStateLayout;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$id;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.bfk;
import com.oplus.aiunit.vision.dxg;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.ggl;
import com.oplus.aiunit.vision.iha;
import com.oplus.aiunit.vision.ly0;
import com.oplus.aiunit.vision.qxn;
import com.oplus.aiunit.vision.seh;
import com.oplus.aiunit.vision.u1;
import com.oplus.aiunit.vision.xt7;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

@Keep
/* loaded from: classes7.dex */
public class FitCourseRecordVBean extends JViewBean implements Parcelable {
    public static final Parcelable.Creator<FitCourseRecordVBean> CREATOR = new a();
    public int abnormalTrack;
    public int avgHeartRate;
    public int avgSpeed;
    public String biEventId;
    public String courseId;
    public String courseName;
    public int dataSource;
    public String deviceType;
    public int difficultyLevel;
    public int finishNumber;
    public List<Integer> hrZone;
    public Object image;
    public String imageUrlRecord;
    public String imageUrlShare;
    public String imageUrlThumb;
    public boolean isNewTennis;
    public String lstActions;
    public List<TimeStampedData> lstHeartRates;
    public String planId;
    public String recordId;
    public List<TimeStampedData> skipRope;
    public String ssoid;
    public int theoryCalorie;
    public int theoryDuration;
    public int trainFeel;
    public long trainFinishTime;
    public long trainStartTime;
    public int trainType;
    public int trainedActNum;
    public int trainedCalorie;
    public int trainedDuration;

    public class a implements Parcelable.Creator<FitCourseRecordVBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public FitCourseRecordVBean createFromParcel(Parcel parcel) {
            return new FitCourseRecordVBean(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public FitCourseRecordVBean[] newArray(int i) {
            return new FitCourseRecordVBean[i];
        }
    }

    public FitCourseRecordVBean() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onClick$0(View view, Object obj) throws Throwable {
        if (TextUtils.isEmpty(this.biEventId)) {
            ly0.c(this.trainType);
        } else {
            dxg.f(this.biEventId);
        }
        if (TextUtils.isEmpty(this.recordId)) {
            iha.a("onBindViewHolder：数据异常 ");
            return;
        }
        SportRecord sportRecord = new SportRecord();
        sportRecord.setClientDataId(this.recordId);
        sportRecord.setTrackType(this.trainType);
        sportRecord.setStartTime(this.trainStartTime);
        sportRecord.setEndTime(this.trainFinishTime);
        sportRecord.setDeviceType(this.deviceType);
        u1.c().a("/sports/RecordDetailsActivity").withParcelable("EXTRA_KEY_RECORD_SPORT", sportRecord).navigation(xt7.h(view), this.trainType);
    }

    private boolean toTrainRecordDetail() {
        return bfk.e(this.trainType);
    }

    @Override // com.heytap.sporthealth.blib.adapter.vb.JViewBean
    public int bindLayout() {
        return R$layout.item_his_fit_course_record;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean isTryViewVideo() {
        return this.trainFinishTime > 0;
    }

    @Override // com.heytap.sporthealth.blib.adapter.face.IRecvData
    @SuppressLint({"CheckResult"})
    public void onBindViewHolder(JViewHolder jViewHolder, int i, @Nullable List<Object> list, @Nullable OnViewClickListener onViewClickListener) {
        int i2;
        Object obj = this.image;
        if (obj instanceof Integer) {
            Drawable drawable = jViewHolder.itemView.getContext().getDrawable(((Integer) this.image).intValue());
            f2b.o("onBindViewHolder", "iconDrawable:" + drawable.getClass());
            if (drawable instanceof VectorDrawable) {
                drawable.setColorFilter(ViewCompat.MEASURED_STATE_MASK, PorterDuff.Mode.SRC_ATOP);
            }
            ImageView imageView = (ImageView) jViewHolder.getView(R$id.fit_course_record_cover);
            imageView.setImageDrawable(drawable);
            imageView.setBackgroundResource(R$drawable.sports_record_icon_background);
        } else {
            qxn.i(jViewHolder, R$id.fit_course_record_cover, obj);
        }
        jViewHolder.setText(R$id.fit_course_record_title, ggl.a(this.courseName)).setText(com.heytap.health.sport.R$id.fit_course_record_time, DateUtils.formatDateTime(xt7.i(), this.trainStartTime, 16));
        if (this.abnormalTrack != 1000 || (i2 = this.trainType) == 9 || i2 == 12) {
            jViewHolder.goneViews(com.heytap.health.sport.R$id.repeat_record);
        } else {
            int i3 = com.heytap.health.sport.R$id.repeat_record;
            TextView textView = (TextView) jViewHolder.visibleViews(i3).getView(i3);
            float fG = MultiStateLayout.g(2.3f);
            int iG = MultiStateLayout.g(0.7f);
            int i4 = R$color.black_50alpha;
            qxn.a(textView, fG, iG, xt7.b(i4), xt7.b(i4));
            textView.setText(R$string.sports_repeat_record);
        }
        if ("Watch".equals(this.deviceType)) {
            int i5 = com.heytap.health.sport.R$id.fit_record_icon_watch;
            jViewHolder.visibleViews(i5);
            jViewHolder.setImageResource(i5, com.heytap.health.sport.R$drawable.fit_record_icon_watch);
        } else if ("Band".equals(this.deviceType)) {
            int i6 = com.heytap.health.sport.R$id.fit_record_icon_watch;
            jViewHolder.visibleViews(i6);
            jViewHolder.setImageResource(i6, com.heytap.health.sport.R$drawable.fit_record_icon_band);
        } else {
            jViewHolder.goneViews(com.heytap.health.sport.R$id.fit_record_icon_watch);
        }
        if (this.dataSource == 1) {
            jViewHolder.visibleViews(com.heytap.health.sport.R$id.fit_record_icon_treadmill);
        } else {
            jViewHolder.goneViews(com.heytap.health.sport.R$id.fit_record_icon_treadmill);
        }
        onClick(jViewHolder.itemView);
    }

    @SuppressLint({"CheckResult"})
    public void onClick(final View view) {
        seh.b(view).d(new a04() { // from class: com.oplus.aiunit.vision.lu7
            @Override // com.oplus.aiunit.vision.a04
            public final void accept(Object obj) throws Throwable {
                this.i.lambda$onClick$0(view, obj);
            }
        });
    }

    public String toString() {
        return "FitCourseRecordVBean{trainType=" + this.trainType + ", finishNumber=" + this.finishNumber + ", courseName='" + this.courseName + "', planId='" + this.planId + "', trainedDuration=" + this.trainedDuration + ", theoryDuration=" + this.theoryDuration + ", theoryCalorie=" + this.theoryCalorie + ", trainedCalorie=" + this.trainedCalorie + ", lstActions='" + this.lstActions + '\'' + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.imageUrlRecord);
        parcel.writeString(this.imageUrlShare);
        parcel.writeString(this.imageUrlThumb);
        parcel.writeString(this.recordId);
        parcel.writeLong(this.trainStartTime);
        parcel.writeLong(this.trainFinishTime);
        parcel.writeInt(this.trainType);
        parcel.writeInt(this.finishNumber);
        parcel.writeInt(this.avgHeartRate);
        parcel.writeString(this.courseName);
        parcel.writeString(this.ssoid);
        parcel.writeString(this.courseId);
        parcel.writeString(this.planId);
        parcel.writeInt(this.trainedDuration);
        parcel.writeInt(this.theoryDuration);
        parcel.writeInt(this.theoryCalorie);
        parcel.writeInt(this.trainedCalorie);
        parcel.writeInt(this.trainedActNum);
        parcel.writeInt(this.trainFeel);
        parcel.writeTypedList(this.lstHeartRates);
        parcel.writeString(this.lstActions);
        parcel.writeInt(this.difficultyLevel);
        parcel.writeInt(this.abnormalTrack);
        parcel.writeString(this.deviceType);
        parcel.writeInt(this.dataSource);
    }

    public FitCourseRecordVBean(Parcel parcel) {
        this.imageUrlRecord = parcel.readString();
        this.imageUrlShare = parcel.readString();
        this.imageUrlThumb = parcel.readString();
        this.recordId = parcel.readString();
        this.trainStartTime = parcel.readLong();
        this.trainFinishTime = parcel.readLong();
        this.trainType = parcel.readInt();
        this.finishNumber = parcel.readInt();
        this.avgHeartRate = parcel.readInt();
        this.courseName = parcel.readString();
        this.ssoid = parcel.readString();
        this.courseId = parcel.readString();
        this.planId = parcel.readString();
        this.trainedDuration = parcel.readInt();
        this.theoryDuration = parcel.readInt();
        this.theoryCalorie = parcel.readInt();
        this.trainedCalorie = parcel.readInt();
        this.trainedActNum = parcel.readInt();
        this.trainFeel = parcel.readInt();
        this.lstHeartRates = parcel.createTypedArrayList(TimeStampedData.CREATOR);
        this.lstActions = parcel.readString();
        this.difficultyLevel = parcel.readInt();
        this.abnormalTrack = parcel.readInt();
        this.deviceType = parcel.readString();
        this.dataSource = parcel.readInt();
    }
}

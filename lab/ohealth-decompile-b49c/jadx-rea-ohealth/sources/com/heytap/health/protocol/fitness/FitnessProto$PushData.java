package com.heytap.health.protocol.fitness;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.heytap.health.protocol.fitness.FitnessProto$AFibContent;
import com.heytap.health.protocol.fitness.FitnessProto$DailyActivityContent;
import com.heytap.health.protocol.fitness.FitnessProto$ECGReportContent;
import com.heytap.health.protocol.fitness.FitnessProto$FallRecord;
import com.heytap.health.protocol.fitness.FitnessProto$HeartRateContent;
import com.heytap.health.protocol.fitness.FitnessProto$PraiseContent;
import com.oplus.aiunit.vision.gv7;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class FitnessProto$PushData extends GeneratedMessageLite<FitnessProto$PushData, Builder> implements FitnessProto$PushDataOrBuilder {
    public static final int ACTIVITY_CONTENT_FIELD_NUMBER = 4;
    public static final int AFIB_CONTENT_FIELD_NUMBER = 8;
    private static final FitnessProto$PushData DEFAULT_INSTANCE;
    public static final int ECG_REPORT_CONTENT_FIELD_NUMBER = 6;
    public static final int FALL_RECORD_CONTENT_FIELD_NUMBER = 9;
    public static final int HEART_RATE_CONTENT_FIELD_NUMBER = 5;
    private static volatile Parser<FitnessProto$PushData> PARSER = null;
    public static final int PRAISE_CONTENT_FIELD_NUMBER = 7;
    public static final int TIME_FIELD_NUMBER = 1;
    public static final int TYPE_FIELD_NUMBER = 2;
    public static final int USER_ID_FIELD_NUMBER = 3;
    public static final int USER_NICKNAME_FIELD_NUMBER = 10;
    private Object content_;
    private int time_;
    private int type_;
    private int contentCase_ = 0;
    private String userId_ = "";
    private String userNickname_ = "";

    public static final class Builder extends GeneratedMessageLite.Builder<FitnessProto$PushData, Builder> implements FitnessProto$PushDataOrBuilder {
        public Builder clearActivityContent() {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).clearActivityContent();
            return this;
        }

        public Builder clearAfibContent() {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).clearAfibContent();
            return this;
        }

        public Builder clearContent() {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).clearContent();
            return this;
        }

        public Builder clearEcgReportContent() {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).clearEcgReportContent();
            return this;
        }

        public Builder clearFallRecordContent() {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).clearFallRecordContent();
            return this;
        }

        public Builder clearHeartRateContent() {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).clearHeartRateContent();
            return this;
        }

        public Builder clearPraiseContent() {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).clearPraiseContent();
            return this;
        }

        public Builder clearTime() {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).clearTime();
            return this;
        }

        public Builder clearType() {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).clearType();
            return this;
        }

        public Builder clearUserId() {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).clearUserId();
            return this;
        }

        public Builder clearUserNickname() {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).clearUserNickname();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
        public FitnessProto$DailyActivityContent getActivityContent() {
            return ((FitnessProto$PushData) this.instance).getActivityContent();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
        public FitnessProto$AFibContent getAfibContent() {
            return ((FitnessProto$PushData) this.instance).getAfibContent();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
        public ContentCase getContentCase() {
            return ((FitnessProto$PushData) this.instance).getContentCase();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
        public FitnessProto$ECGReportContent getEcgReportContent() {
            return ((FitnessProto$PushData) this.instance).getEcgReportContent();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
        public FitnessProto$FallRecord getFallRecordContent() {
            return ((FitnessProto$PushData) this.instance).getFallRecordContent();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
        public FitnessProto$HeartRateContent getHeartRateContent() {
            return ((FitnessProto$PushData) this.instance).getHeartRateContent();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
        public FitnessProto$PraiseContent getPraiseContent() {
            return ((FitnessProto$PushData) this.instance).getPraiseContent();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
        public int getTime() {
            return ((FitnessProto$PushData) this.instance).getTime();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
        public FitnessProto$PushDataType getType() {
            return ((FitnessProto$PushData) this.instance).getType();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
        public int getTypeValue() {
            return ((FitnessProto$PushData) this.instance).getTypeValue();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
        public String getUserId() {
            return ((FitnessProto$PushData) this.instance).getUserId();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
        public ByteString getUserIdBytes() {
            return ((FitnessProto$PushData) this.instance).getUserIdBytes();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
        public String getUserNickname() {
            return ((FitnessProto$PushData) this.instance).getUserNickname();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
        public ByteString getUserNicknameBytes() {
            return ((FitnessProto$PushData) this.instance).getUserNicknameBytes();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
        public boolean hasActivityContent() {
            return ((FitnessProto$PushData) this.instance).hasActivityContent();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
        public boolean hasAfibContent() {
            return ((FitnessProto$PushData) this.instance).hasAfibContent();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
        public boolean hasEcgReportContent() {
            return ((FitnessProto$PushData) this.instance).hasEcgReportContent();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
        public boolean hasFallRecordContent() {
            return ((FitnessProto$PushData) this.instance).hasFallRecordContent();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
        public boolean hasHeartRateContent() {
            return ((FitnessProto$PushData) this.instance).hasHeartRateContent();
        }

        @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
        public boolean hasPraiseContent() {
            return ((FitnessProto$PushData) this.instance).hasPraiseContent();
        }

        public Builder mergeActivityContent(FitnessProto$DailyActivityContent fitnessProto$DailyActivityContent) {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).mergeActivityContent(fitnessProto$DailyActivityContent);
            return this;
        }

        public Builder mergeAfibContent(FitnessProto$AFibContent fitnessProto$AFibContent) {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).mergeAfibContent(fitnessProto$AFibContent);
            return this;
        }

        public Builder mergeEcgReportContent(FitnessProto$ECGReportContent fitnessProto$ECGReportContent) {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).mergeEcgReportContent(fitnessProto$ECGReportContent);
            return this;
        }

        public Builder mergeFallRecordContent(FitnessProto$FallRecord fitnessProto$FallRecord) {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).mergeFallRecordContent(fitnessProto$FallRecord);
            return this;
        }

        public Builder mergeHeartRateContent(FitnessProto$HeartRateContent fitnessProto$HeartRateContent) {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).mergeHeartRateContent(fitnessProto$HeartRateContent);
            return this;
        }

        public Builder mergePraiseContent(FitnessProto$PraiseContent fitnessProto$PraiseContent) {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).mergePraiseContent(fitnessProto$PraiseContent);
            return this;
        }

        public Builder setActivityContent(FitnessProto$DailyActivityContent fitnessProto$DailyActivityContent) {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).setActivityContent(fitnessProto$DailyActivityContent);
            return this;
        }

        public Builder setAfibContent(FitnessProto$AFibContent fitnessProto$AFibContent) {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).setAfibContent(fitnessProto$AFibContent);
            return this;
        }

        public Builder setEcgReportContent(FitnessProto$ECGReportContent fitnessProto$ECGReportContent) {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).setEcgReportContent(fitnessProto$ECGReportContent);
            return this;
        }

        public Builder setFallRecordContent(FitnessProto$FallRecord fitnessProto$FallRecord) {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).setFallRecordContent(fitnessProto$FallRecord);
            return this;
        }

        public Builder setHeartRateContent(FitnessProto$HeartRateContent fitnessProto$HeartRateContent) {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).setHeartRateContent(fitnessProto$HeartRateContent);
            return this;
        }

        public Builder setPraiseContent(FitnessProto$PraiseContent fitnessProto$PraiseContent) {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).setPraiseContent(fitnessProto$PraiseContent);
            return this;
        }

        public Builder setTime(int i) {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).setTime(i);
            return this;
        }

        public Builder setType(FitnessProto$PushDataType fitnessProto$PushDataType) {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).setType(fitnessProto$PushDataType);
            return this;
        }

        public Builder setTypeValue(int i) {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).setTypeValue(i);
            return this;
        }

        public Builder setUserId(String str) {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).setUserId(str);
            return this;
        }

        public Builder setUserIdBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).setUserIdBytes(byteString);
            return this;
        }

        public Builder setUserNickname(String str) {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).setUserNickname(str);
            return this;
        }

        public Builder setUserNicknameBytes(ByteString byteString) throws IllegalArgumentException {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).setUserNicknameBytes(byteString);
            return this;
        }

        private Builder() {
            super(FitnessProto$PushData.DEFAULT_INSTANCE);
        }

        public Builder setActivityContent(FitnessProto$DailyActivityContent.Builder builder) {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).setActivityContent(builder.build());
            return this;
        }

        public Builder setAfibContent(FitnessProto$AFibContent.Builder builder) {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).setAfibContent(builder.build());
            return this;
        }

        public Builder setEcgReportContent(FitnessProto$ECGReportContent.Builder builder) {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).setEcgReportContent(builder.build());
            return this;
        }

        public Builder setFallRecordContent(FitnessProto$FallRecord.Builder builder) {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).setFallRecordContent(builder.build());
            return this;
        }

        public Builder setHeartRateContent(FitnessProto$HeartRateContent.Builder builder) {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).setHeartRateContent(builder.build());
            return this;
        }

        public Builder setPraiseContent(FitnessProto$PraiseContent.Builder builder) {
            copyOnWrite();
            ((FitnessProto$PushData) this.instance).setPraiseContent(builder.build());
            return this;
        }
    }

    public enum ContentCase {
        ACTIVITY_CONTENT(4),
        HEART_RATE_CONTENT(5),
        ECG_REPORT_CONTENT(6),
        PRAISE_CONTENT(7),
        AFIB_CONTENT(8),
        FALL_RECORD_CONTENT(9),
        CONTENT_NOT_SET(0);

        private final int value;

        ContentCase(int i) {
            this.value = i;
        }

        public static ContentCase forNumber(int i) {
            if (i == 0) {
                return CONTENT_NOT_SET;
            }
            switch (i) {
                case 4:
                    return ACTIVITY_CONTENT;
                case 5:
                    return HEART_RATE_CONTENT;
                case 6:
                    return ECG_REPORT_CONTENT;
                case 7:
                    return PRAISE_CONTENT;
                case 8:
                    return AFIB_CONTENT;
                case 9:
                    return FALL_RECORD_CONTENT;
                default:
                    return null;
            }
        }

        public int getNumber() {
            return this.value;
        }

        @Deprecated
        public static ContentCase valueOf(int i) {
            return forNumber(i);
        }
    }

    static {
        FitnessProto$PushData fitnessProto$PushData = new FitnessProto$PushData();
        DEFAULT_INSTANCE = fitnessProto$PushData;
        GeneratedMessageLite.registerDefaultInstance(FitnessProto$PushData.class, fitnessProto$PushData);
    }

    private FitnessProto$PushData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearActivityContent() {
        if (this.contentCase_ == 4) {
            this.contentCase_ = 0;
            this.content_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearAfibContent() {
        if (this.contentCase_ == 8) {
            this.contentCase_ = 0;
            this.content_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearContent() {
        this.contentCase_ = 0;
        this.content_ = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearEcgReportContent() {
        if (this.contentCase_ == 6) {
            this.contentCase_ = 0;
            this.content_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearFallRecordContent() {
        if (this.contentCase_ == 9) {
            this.contentCase_ = 0;
            this.content_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearHeartRateContent() {
        if (this.contentCase_ == 5) {
            this.contentCase_ = 0;
            this.content_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearPraiseContent() {
        if (this.contentCase_ == 7) {
            this.contentCase_ = 0;
            this.content_ = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearTime() {
        this.time_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearType() {
        this.type_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUserId() {
        this.userId_ = getDefaultInstance().getUserId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearUserNickname() {
        this.userNickname_ = getDefaultInstance().getUserNickname();
    }

    public static FitnessProto$PushData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeActivityContent(FitnessProto$DailyActivityContent fitnessProto$DailyActivityContent) {
        fitnessProto$DailyActivityContent.getClass();
        if (this.contentCase_ != 4 || this.content_ == FitnessProto$DailyActivityContent.getDefaultInstance()) {
            this.content_ = fitnessProto$DailyActivityContent;
        } else {
            this.content_ = FitnessProto$DailyActivityContent.newBuilder((FitnessProto$DailyActivityContent) this.content_).mergeFrom((FitnessProto$DailyActivityContent.Builder) fitnessProto$DailyActivityContent).buildPartial();
        }
        this.contentCase_ = 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeAfibContent(FitnessProto$AFibContent fitnessProto$AFibContent) {
        fitnessProto$AFibContent.getClass();
        if (this.contentCase_ != 8 || this.content_ == FitnessProto$AFibContent.getDefaultInstance()) {
            this.content_ = fitnessProto$AFibContent;
        } else {
            this.content_ = FitnessProto$AFibContent.newBuilder((FitnessProto$AFibContent) this.content_).mergeFrom((FitnessProto$AFibContent.Builder) fitnessProto$AFibContent).buildPartial();
        }
        this.contentCase_ = 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeEcgReportContent(FitnessProto$ECGReportContent fitnessProto$ECGReportContent) {
        fitnessProto$ECGReportContent.getClass();
        if (this.contentCase_ != 6 || this.content_ == FitnessProto$ECGReportContent.getDefaultInstance()) {
            this.content_ = fitnessProto$ECGReportContent;
        } else {
            this.content_ = FitnessProto$ECGReportContent.newBuilder((FitnessProto$ECGReportContent) this.content_).mergeFrom((FitnessProto$ECGReportContent.Builder) fitnessProto$ECGReportContent).buildPartial();
        }
        this.contentCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeFallRecordContent(FitnessProto$FallRecord fitnessProto$FallRecord) {
        fitnessProto$FallRecord.getClass();
        if (this.contentCase_ != 9 || this.content_ == FitnessProto$FallRecord.getDefaultInstance()) {
            this.content_ = fitnessProto$FallRecord;
        } else {
            this.content_ = FitnessProto$FallRecord.newBuilder((FitnessProto$FallRecord) this.content_).mergeFrom((FitnessProto$FallRecord.Builder) fitnessProto$FallRecord).buildPartial();
        }
        this.contentCase_ = 9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergeHeartRateContent(FitnessProto$HeartRateContent fitnessProto$HeartRateContent) {
        fitnessProto$HeartRateContent.getClass();
        if (this.contentCase_ != 5 || this.content_ == FitnessProto$HeartRateContent.getDefaultInstance()) {
            this.content_ = fitnessProto$HeartRateContent;
        } else {
            this.content_ = FitnessProto$HeartRateContent.newBuilder((FitnessProto$HeartRateContent) this.content_).mergeFrom((FitnessProto$HeartRateContent.Builder) fitnessProto$HeartRateContent).buildPartial();
        }
        this.contentCase_ = 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mergePraiseContent(FitnessProto$PraiseContent fitnessProto$PraiseContent) {
        fitnessProto$PraiseContent.getClass();
        if (this.contentCase_ != 7 || this.content_ == FitnessProto$PraiseContent.getDefaultInstance()) {
            this.content_ = fitnessProto$PraiseContent;
        } else {
            this.content_ = FitnessProto$PraiseContent.newBuilder((FitnessProto$PraiseContent) this.content_).mergeFrom((FitnessProto$PraiseContent.Builder) fitnessProto$PraiseContent).buildPartial();
        }
        this.contentCase_ = 7;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static FitnessProto$PushData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$PushData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$PushData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FitnessProto$PushData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<FitnessProto$PushData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setActivityContent(FitnessProto$DailyActivityContent fitnessProto$DailyActivityContent) {
        fitnessProto$DailyActivityContent.getClass();
        this.content_ = fitnessProto$DailyActivityContent;
        this.contentCase_ = 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAfibContent(FitnessProto$AFibContent fitnessProto$AFibContent) {
        fitnessProto$AFibContent.getClass();
        this.content_ = fitnessProto$AFibContent;
        this.contentCase_ = 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEcgReportContent(FitnessProto$ECGReportContent fitnessProto$ECGReportContent) {
        fitnessProto$ECGReportContent.getClass();
        this.content_ = fitnessProto$ECGReportContent;
        this.contentCase_ = 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFallRecordContent(FitnessProto$FallRecord fitnessProto$FallRecord) {
        fitnessProto$FallRecord.getClass();
        this.content_ = fitnessProto$FallRecord;
        this.contentCase_ = 9;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHeartRateContent(FitnessProto$HeartRateContent fitnessProto$HeartRateContent) {
        fitnessProto$HeartRateContent.getClass();
        this.content_ = fitnessProto$HeartRateContent;
        this.contentCase_ = 5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPraiseContent(FitnessProto$PraiseContent fitnessProto$PraiseContent) {
        fitnessProto$PraiseContent.getClass();
        this.content_ = fitnessProto$PraiseContent;
        this.contentCase_ = 7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTime(int i) {
        this.time_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setType(FitnessProto$PushDataType fitnessProto$PushDataType) {
        this.type_ = fitnessProto$PushDataType.getNumber();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTypeValue(int i) {
        this.type_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUserId(String str) {
        str.getClass();
        this.userId_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUserIdBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.userId_ = byteString.toStringUtf8();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUserNickname(String str) {
        str.getClass();
        this.userNickname_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUserNicknameBytes(ByteString byteString) throws IllegalArgumentException {
        AbstractMessageLite.checkByteStringIsUtf8(byteString);
        this.userNickname_ = byteString.toStringUtf8();
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = gv7.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new FitnessProto$PushData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\n\u0001\u0000\u0001\n\n\u0000\u0000\u0000\u0001\u0004\u0002\f\u0003Ȉ\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000\b<\u0000\t<\u0000\nȈ", new Object[]{"content_", "contentCase_", "time_", "type_", "userId_", FitnessProto$DailyActivityContent.class, FitnessProto$HeartRateContent.class, FitnessProto$ECGReportContent.class, FitnessProto$PraiseContent.class, FitnessProto$AFibContent.class, FitnessProto$FallRecord.class, "userNickname_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<FitnessProto$PushData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (FitnessProto$PushData.class) {
                    try {
                        defaultInstanceBasedParser = PARSER;
                        if (defaultInstanceBasedParser == null) {
                            defaultInstanceBasedParser = new GeneratedMessageLite.DefaultInstanceBasedParser(DEFAULT_INSTANCE);
                            PARSER = defaultInstanceBasedParser;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return defaultInstanceBasedParser;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
    public FitnessProto$DailyActivityContent getActivityContent() {
        return this.contentCase_ == 4 ? (FitnessProto$DailyActivityContent) this.content_ : FitnessProto$DailyActivityContent.getDefaultInstance();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
    public FitnessProto$AFibContent getAfibContent() {
        return this.contentCase_ == 8 ? (FitnessProto$AFibContent) this.content_ : FitnessProto$AFibContent.getDefaultInstance();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
    public ContentCase getContentCase() {
        return ContentCase.forNumber(this.contentCase_);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
    public FitnessProto$ECGReportContent getEcgReportContent() {
        return this.contentCase_ == 6 ? (FitnessProto$ECGReportContent) this.content_ : FitnessProto$ECGReportContent.getDefaultInstance();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
    public FitnessProto$FallRecord getFallRecordContent() {
        return this.contentCase_ == 9 ? (FitnessProto$FallRecord) this.content_ : FitnessProto$FallRecord.getDefaultInstance();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
    public FitnessProto$HeartRateContent getHeartRateContent() {
        return this.contentCase_ == 5 ? (FitnessProto$HeartRateContent) this.content_ : FitnessProto$HeartRateContent.getDefaultInstance();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
    public FitnessProto$PraiseContent getPraiseContent() {
        return this.contentCase_ == 7 ? (FitnessProto$PraiseContent) this.content_ : FitnessProto$PraiseContent.getDefaultInstance();
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
    public int getTime() {
        return this.time_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
    public FitnessProto$PushDataType getType() {
        FitnessProto$PushDataType fitnessProto$PushDataTypeForNumber = FitnessProto$PushDataType.forNumber(this.type_);
        return fitnessProto$PushDataTypeForNumber == null ? FitnessProto$PushDataType.UNRECOGNIZED : fitnessProto$PushDataTypeForNumber;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
    public int getTypeValue() {
        return this.type_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
    public String getUserId() {
        return this.userId_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
    public ByteString getUserIdBytes() {
        return ByteString.copyFromUtf8(this.userId_);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
    public String getUserNickname() {
        return this.userNickname_;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
    public ByteString getUserNicknameBytes() {
        return ByteString.copyFromUtf8(this.userNickname_);
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
    public boolean hasActivityContent() {
        return this.contentCase_ == 4;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
    public boolean hasAfibContent() {
        return this.contentCase_ == 8;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
    public boolean hasEcgReportContent() {
        return this.contentCase_ == 6;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
    public boolean hasFallRecordContent() {
        return this.contentCase_ == 9;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
    public boolean hasHeartRateContent() {
        return this.contentCase_ == 5;
    }

    @Override // com.heytap.health.protocol.fitness.FitnessProto$PushDataOrBuilder
    public boolean hasPraiseContent() {
        return this.contentCase_ == 7;
    }

    public static Builder newBuilder(FitnessProto$PushData fitnessProto$PushData) {
        return DEFAULT_INSTANCE.createBuilder(fitnessProto$PushData);
    }

    public static FitnessProto$PushData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$PushData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$PushData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$PushData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static FitnessProto$PushData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FitnessProto$PushData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FitnessProto$PushData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$PushData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static FitnessProto$PushData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FitnessProto$PushData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FitnessProto$PushData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (FitnessProto$PushData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static FitnessProto$PushData parseFrom(InputStream inputStream) throws IOException {
        return (FitnessProto$PushData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FitnessProto$PushData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$PushData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static FitnessProto$PushData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (FitnessProto$PushData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static FitnessProto$PushData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (FitnessProto$PushData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}

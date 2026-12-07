package com.heytap.health.protocol.fitness;

import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Parser;
import com.oplus.aiunit.vision.tb8;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class GameAssistantProto$GameRoundData extends GeneratedMessageLite<GameAssistantProto$GameRoundData, Builder> implements GameAssistantProto$GameRoundDataOrBuilder {
    private static final GameAssistantProto$GameRoundData DEFAULT_INSTANCE;
    public static final int GAME_ID_FIELD_NUMBER = 1;
    public static final int GAME_REPORT_CALORIE_FIELD_NUMBER = 3;
    public static final int GAME_REPORT_HR_DETAIL_FIELD_NUMBER = 4;
    public static final int GAME_REPORT_HR_INTERVAL_FIELD_NUMBER = 5;
    public static final int GAME_REPORT_START_TIME_FIELD_NUMBER = 2;
    public static final int GAME_REPORT_STRESS_AVG_FIELD_NUMBER = 6;
    private static volatile Parser<GameAssistantProto$GameRoundData> PARSER;
    private int gameId_;
    private int gameReportCalorie_;
    private ByteString gameReportHrDetail_ = ByteString.EMPTY;
    private int gameReportHrInterval_;
    private int gameReportStartTime_;
    private int gameReportStressAvg_;

    public static final class Builder extends GeneratedMessageLite.Builder<GameAssistantProto$GameRoundData, Builder> implements GameAssistantProto$GameRoundDataOrBuilder {
        public Builder clearGameId() {
            copyOnWrite();
            ((GameAssistantProto$GameRoundData) this.instance).clearGameId();
            return this;
        }

        public Builder clearGameReportCalorie() {
            copyOnWrite();
            ((GameAssistantProto$GameRoundData) this.instance).clearGameReportCalorie();
            return this;
        }

        public Builder clearGameReportHrDetail() {
            copyOnWrite();
            ((GameAssistantProto$GameRoundData) this.instance).clearGameReportHrDetail();
            return this;
        }

        public Builder clearGameReportHrInterval() {
            copyOnWrite();
            ((GameAssistantProto$GameRoundData) this.instance).clearGameReportHrInterval();
            return this;
        }

        public Builder clearGameReportStartTime() {
            copyOnWrite();
            ((GameAssistantProto$GameRoundData) this.instance).clearGameReportStartTime();
            return this;
        }

        public Builder clearGameReportStressAvg() {
            copyOnWrite();
            ((GameAssistantProto$GameRoundData) this.instance).clearGameReportStressAvg();
            return this;
        }

        @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameRoundDataOrBuilder
        public int getGameId() {
            return ((GameAssistantProto$GameRoundData) this.instance).getGameId();
        }

        @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameRoundDataOrBuilder
        public int getGameReportCalorie() {
            return ((GameAssistantProto$GameRoundData) this.instance).getGameReportCalorie();
        }

        @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameRoundDataOrBuilder
        public ByteString getGameReportHrDetail() {
            return ((GameAssistantProto$GameRoundData) this.instance).getGameReportHrDetail();
        }

        @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameRoundDataOrBuilder
        public int getGameReportHrInterval() {
            return ((GameAssistantProto$GameRoundData) this.instance).getGameReportHrInterval();
        }

        @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameRoundDataOrBuilder
        public int getGameReportStartTime() {
            return ((GameAssistantProto$GameRoundData) this.instance).getGameReportStartTime();
        }

        @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameRoundDataOrBuilder
        public int getGameReportStressAvg() {
            return ((GameAssistantProto$GameRoundData) this.instance).getGameReportStressAvg();
        }

        public Builder setGameId(int i) {
            copyOnWrite();
            ((GameAssistantProto$GameRoundData) this.instance).setGameId(i);
            return this;
        }

        public Builder setGameReportCalorie(int i) {
            copyOnWrite();
            ((GameAssistantProto$GameRoundData) this.instance).setGameReportCalorie(i);
            return this;
        }

        public Builder setGameReportHrDetail(ByteString byteString) {
            copyOnWrite();
            ((GameAssistantProto$GameRoundData) this.instance).setGameReportHrDetail(byteString);
            return this;
        }

        public Builder setGameReportHrInterval(int i) {
            copyOnWrite();
            ((GameAssistantProto$GameRoundData) this.instance).setGameReportHrInterval(i);
            return this;
        }

        public Builder setGameReportStartTime(int i) {
            copyOnWrite();
            ((GameAssistantProto$GameRoundData) this.instance).setGameReportStartTime(i);
            return this;
        }

        public Builder setGameReportStressAvg(int i) {
            copyOnWrite();
            ((GameAssistantProto$GameRoundData) this.instance).setGameReportStressAvg(i);
            return this;
        }

        private Builder() {
            super(GameAssistantProto$GameRoundData.DEFAULT_INSTANCE);
        }
    }

    static {
        GameAssistantProto$GameRoundData gameAssistantProto$GameRoundData = new GameAssistantProto$GameRoundData();
        DEFAULT_INSTANCE = gameAssistantProto$GameRoundData;
        GeneratedMessageLite.registerDefaultInstance(GameAssistantProto$GameRoundData.class, gameAssistantProto$GameRoundData);
    }

    private GameAssistantProto$GameRoundData() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGameId() {
        this.gameId_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGameReportCalorie() {
        this.gameReportCalorie_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGameReportHrDetail() {
        this.gameReportHrDetail_ = getDefaultInstance().getGameReportHrDetail();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGameReportHrInterval() {
        this.gameReportHrInterval_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGameReportStartTime() {
        this.gameReportStartTime_ = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearGameReportStressAvg() {
        this.gameReportStressAvg_ = 0;
    }

    public static GameAssistantProto$GameRoundData getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static GameAssistantProto$GameRoundData parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (GameAssistantProto$GameRoundData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static GameAssistantProto$GameRoundData parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (GameAssistantProto$GameRoundData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static Parser<GameAssistantProto$GameRoundData> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGameId(int i) {
        this.gameId_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGameReportCalorie(int i) {
        this.gameReportCalorie_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGameReportHrDetail(ByteString byteString) {
        byteString.getClass();
        this.gameReportHrDetail_ = byteString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGameReportHrInterval(int i) {
        this.gameReportHrInterval_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGameReportStartTime(int i) {
        this.gameReportStartTime_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGameReportStressAvg(int i) {
        this.gameReportStressAvg_ = i;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    public final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        Parser defaultInstanceBasedParser;
        int i = tb8.a[methodToInvoke.ordinal()];
        switch (i) {
            case 1:
                return new GameAssistantProto$GameRoundData();
            case 2:
                return new Builder();
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u000b\u0002\u000b\u0003\u000b\u0004\n\u0005\u000b\u0006\u000b", new Object[]{"gameId_", "gameReportStartTime_", "gameReportCalorie_", "gameReportHrDetail_", "gameReportHrInterval_", "gameReportStressAvg_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                Parser<GameAssistantProto$GameRoundData> parser = PARSER;
                if (parser != null) {
                    return parser;
                }
                synchronized (GameAssistantProto$GameRoundData.class) {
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

    @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameRoundDataOrBuilder
    public int getGameId() {
        return this.gameId_;
    }

    @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameRoundDataOrBuilder
    public int getGameReportCalorie() {
        return this.gameReportCalorie_;
    }

    @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameRoundDataOrBuilder
    public ByteString getGameReportHrDetail() {
        return this.gameReportHrDetail_;
    }

    @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameRoundDataOrBuilder
    public int getGameReportHrInterval() {
        return this.gameReportHrInterval_;
    }

    @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameRoundDataOrBuilder
    public int getGameReportStartTime() {
        return this.gameReportStartTime_;
    }

    @Override // com.heytap.health.protocol.fitness.GameAssistantProto$GameRoundDataOrBuilder
    public int getGameReportStressAvg() {
        return this.gameReportStressAvg_;
    }

    public static Builder newBuilder(GameAssistantProto$GameRoundData gameAssistantProto$GameRoundData) {
        return DEFAULT_INSTANCE.createBuilder(gameAssistantProto$GameRoundData);
    }

    public static GameAssistantProto$GameRoundData parseDelimitedFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (GameAssistantProto$GameRoundData) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static GameAssistantProto$GameRoundData parseFrom(ByteBuffer byteBuffer, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (GameAssistantProto$GameRoundData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, extensionRegistryLite);
    }

    public static GameAssistantProto$GameRoundData parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (GameAssistantProto$GameRoundData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static GameAssistantProto$GameRoundData parseFrom(ByteString byteString, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (GameAssistantProto$GameRoundData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, extensionRegistryLite);
    }

    public static GameAssistantProto$GameRoundData parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (GameAssistantProto$GameRoundData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static GameAssistantProto$GameRoundData parseFrom(byte[] bArr, ExtensionRegistryLite extensionRegistryLite) throws InvalidProtocolBufferException {
        return (GameAssistantProto$GameRoundData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, extensionRegistryLite);
    }

    public static GameAssistantProto$GameRoundData parseFrom(InputStream inputStream) throws IOException {
        return (GameAssistantProto$GameRoundData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static GameAssistantProto$GameRoundData parseFrom(InputStream inputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (GameAssistantProto$GameRoundData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, extensionRegistryLite);
    }

    public static GameAssistantProto$GameRoundData parseFrom(CodedInputStream codedInputStream) throws IOException {
        return (GameAssistantProto$GameRoundData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream);
    }

    public static GameAssistantProto$GameRoundData parseFrom(CodedInputStream codedInputStream, ExtensionRegistryLite extensionRegistryLite) throws IOException {
        return (GameAssistantProto$GameRoundData) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, codedInputStream, extensionRegistryLite);
    }
}

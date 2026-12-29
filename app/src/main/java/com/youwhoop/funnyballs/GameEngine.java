package com.youwhoop.funnyballs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: GameEngine.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0017\n\u0002\u0010 \n\u0002\b\u0010\u0018\u0000 X2\u00020\u0001:\u0002XYB\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J>\u0010/\u001a\u0002002\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u0010022\u0006\u00103\u001a\u00020\u00102\u0006\u00104\u001a\u00020\u00102\u0006\u00105\u001a\u00020\u00102\u0006\u00106\u001a\u00020\u00102\u0006\u00107\u001a\u00020\u0010H\u0002J\b\u00108\u001a\u000200H\u0002J\b\u00109\u001a\u000200H\u0002J\u0006\u0010:\u001a\u000200J\u0010\u0010;\u001a\u00020\u00102\u0006\u0010<\u001a\u00020\u0010H\u0002J\u0016\u0010=\u001a\u00020\u00102\u0006\u00103\u001a\u00020\u00102\u0006\u00104\u001a\u00020\u0010J\u001e\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00100!2\u0006\u0010?\u001a\u00020\u00102\u0006\u0010@\u001a\u00020\u0010H\u0002J\u0018\u0010A\u001a\u00020\u00102\u0006\u00103\u001a\u00020\u00102\u0006\u00104\u001a\u00020\u0010H\u0002J\u0018\u0010B\u001a\u00020\f2\u0006\u00103\u001a\u00020\u00102\u0006\u00104\u001a\u00020\u0010H\u0002J \u0010C\u001a\u0002002\u0006\u0010D\u001a\u00020\u00072\u0006\u0010E\u001a\u00020\u00072\u0006\u0010F\u001a\u00020\u0007H\u0002J\u0006\u0010G\u001a\u000200J\b\u0010H\u001a\u00020\u0010H\u0002J\u0016\u0010I\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010J2\u0006\u0010K\u001a\u00020\u0010J \u0010I\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010J2\u0006\u0010L\u001a\u00020\u00102\u0006\u0010M\u001a\u00020\u0010H\u0002J\b\u0010N\u001a\u000200H\u0002J\u000f\u0010O\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0002\u0010PJ\b\u0010Q\u001a\u000200H\u0002J\u0016\u0010R\u001a\u00020\f2\u0006\u0010L\u001a\u00020\u00102\u0006\u0010M\u001a\u00020\u0010J \u0010S\u001a\u0002002\u0006\u00103\u001a\u00020\u00102\u0006\u00104\u001a\u00020\u00102\u0006\u0010T\u001a\u00020\fH\u0002J\u0010\u0010U\u001a\u00020\u00102\u0006\u0010<\u001a\u00020\u0010H\u0002J\u0016\u0010V\u001a\u00020\f2\u0006\u00103\u001a\u00020\u00102\u0006\u00104\u001a\u00020\u0010J\b\u0010W\u001a\u0004\u0018\u00010 R\u0019\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u000b\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000eR\u0011\u0010\u0018\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000eR\u000e\u0010\u001a\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u001b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00100!2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100!@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010%\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0010@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0012R\u001e\u0010'\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0010@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0012R\u001e\u0010)\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0010@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u0012R\u000e\u0010+\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010-\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0010@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u0012¨\u0006Z"}, d2 = {"Lcom/youwhoop/funnyballs/GameEngine;", "", "rnd", "Ljava/util/Random;", "(Ljava/util/Random;)V", "board", "", "", "getBoard", "()[[I", "[[I", "busy", "", "getBusy", "()Z", "difficulty", "", "getDifficulty", "()I", "setDifficulty", "(I)V", "<set-?>", "gameOver", "getGameOver", "hasSelection", "getHasSelection", "needPreview", "preview", "getPreview", "()[I", "queue", "Lkotlin/collections/ArrayDeque;", "Lcom/youwhoop/funnyballs/GameEngine$Step;", "", "reachable", "getReachable", "()Ljava/util/Set;", "score", "getScore", "selCol", "getSelCol", "selRow", "getSelRow", "spawnColors", "spawnLeft", "vacant", "getVacant", "addRay", "", "out", "", "r", "c", "dr", "dc", "count", "afterStep", "beginSpawn", "clearSelection", "colOf", "i", "colorAt", "computeReachable", "sr", "sc", "idx", "inBoard", "magicDeal", "remove", "magicNum", "magicColor", "newGame", "nextColor", "pathTo", "", "cell", "tr", "tc", "pushNextSpawn", "randomEmptyCell", "()Ljava/lang/Integer;", "refreshPreview", "requestMove", "resolveAt", "fromSpawn", "rowOf", "select", "tick", "Companion", "Step", "app_debug"}, k = 1, mv = {1, GameEngine.N, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class GameEngine {
    public static final int COLORS = 7;
    public static final int EMPTY = 0;
    public static final int MAGIC = 8;
    public static final int N = 9;
    public static final int NEED = 4;
    public static final int SPAWN = 3;
    public static final int START_BALLS = 5;
    private final int[][] board;
    private int difficulty;
    private boolean gameOver;
    private boolean needPreview;
    private final int[] preview;
    private final ArrayDeque<Step> queue;
    private Set<Integer> reachable;
    private final Random rnd;
    private int score;
    private int selCol;
    private int selRow;
    private int[] spawnColors;
    private int spawnLeft;
    private int vacant;
    public static final Companion Companion = new Companion(null);
    private static final int[][] DIRS = {new int[]{0, 1}, new int[]{0, -1}, new int[]{1, 0}, new int[]{-1, 0}};
    private static final int[][] AXIS = {new int[]{0, -1}, new int[]{0, 1}, new int[]{-1, 0}, new int[]{1, 0}, new int[]{-1, -1}, new int[]{1, 1}, new int[]{1, -1}, new int[]{-1, 1}};

    public GameEngine() {
        this(null, 1, null);
    }

    public GameEngine(Random rnd) {
        Intrinsics.checkNotNullParameter(rnd, "rnd");
        this.rnd = rnd;
        int[][] iArr = new int[9][9];
        for (int i = 0; i < 9; i++) {
            int[] iArr2 = new int[9];
            for (int i2 = 0; i2 < 9; i2++) {
                iArr2[i2] = 0;
            }
            iArr[i] = iArr2;
        }
        this.board = iArr;
        this.vacant = 81;
        this.difficulty = 20;
        this.preview = new int[3];
        this.selRow = -1;
        this.selCol = -1;
        this.reachable = SetsKt.emptySet();
        this.queue = new ArrayDeque<>();
        this.spawnColors = new int[3];
    }

    public /* synthetic */ GameEngine(Random random, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Random() : random);
    }

    /* compiled from: GameEngine.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u000e\u0010\n\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/youwhoop/funnyballs/GameEngine$Companion;", "", "()V", "AXIS", "", "", "[[I", "COLORS", "", "DIRS", "EMPTY", "MAGIC", "N", "NEED", "SPAWN", "START_BALLS", "app_debug"}, k = 1, mv = {1, GameEngine.N, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: GameEngine.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0003\u0004\u0005\u0006\u0007B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0005\b\t\n\u000b\f¨\u0006\r"}, d2 = {"Lcom/youwhoop/funnyballs/GameEngine$Step;", "", "()V", "Clear", "Move", "Over", "Preview", "Spawn", "Lcom/youwhoop/funnyballs/GameEngine$Step$Clear;", "Lcom/youwhoop/funnyballs/GameEngine$Step$Move;", "Lcom/youwhoop/funnyballs/GameEngine$Step$Over;", "Lcom/youwhoop/funnyballs/GameEngine$Step$Preview;", "Lcom/youwhoop/funnyballs/GameEngine$Step$Spawn;", "app_debug"}, k = 1, mv = {1, GameEngine.N, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static abstract class Step {
        public /* synthetic */ Step(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* compiled from: GameEngine.kt */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/youwhoop/funnyballs/GameEngine$Step$Move;", "Lcom/youwhoop/funnyballs/GameEngine$Step;", "from", "", "path", "", "to", "(ILjava/util/List;I)V", "getFrom", "()I", "getPath", "()Ljava/util/List;", "getTo", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {1, GameEngine.N, 0}, xi = 48)
        /* loaded from: classes3.dex */
        public static final class Move extends Step {
            private final int from;
            private final List<Integer> path;
            private final int to;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Move copy$default(Move move, int i, List list, int i2, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    i = move.from;
                }
                if ((i3 & 2) != 0) {
                    list = move.path;
                }
                if ((i3 & 4) != 0) {
                    i2 = move.to;
                }
                return move.copy(i, list, i2);
            }

            public final int component1() {
                return this.from;
            }

            public final List<Integer> component2() {
                return this.path;
            }

            public final int component3() {
                return this.to;
            }

            public final Move copy(int i, List<Integer> path, int i2) {
                Intrinsics.checkNotNullParameter(path, "path");
                return new Move(i, path, i2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Move) {
                    Move move = (Move) obj;
                    return this.from == move.from && Intrinsics.areEqual(this.path, move.path) && this.to == move.to;
                }
                return false;
            }

            public int hashCode() {
                return (((this.from * 31) + this.path.hashCode()) * 31) + this.to;
            }

            public String toString() {
                int i = this.from;
                List<Integer> list = this.path;
                return "Move(from=" + i + ", path=" + list + ", to=" + this.to + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Move(int from, List<Integer> path, int to) {
                super(null);
                Intrinsics.checkNotNullParameter(path, "path");
                this.from = from;
                this.path = path;
                this.to = to;
            }

            public final int getFrom() {
                return this.from;
            }

            public final List<Integer> getPath() {
                return this.path;
            }

            public final int getTo() {
                return this.to;
            }
        }

        private Step() {
        }

        /* compiled from: GameEngine.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0002\u0010\u0007J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0004HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0004HÆ\u0003J-\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/youwhoop/funnyballs/GameEngine$Step$Clear;", "Lcom/youwhoop/funnyballs/GameEngine$Step;", "cells", "", "", "total", "gained", "(Ljava/util/List;II)V", "getCells", "()Ljava/util/List;", "getGained", "()I", "getTotal", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {1, GameEngine.N, 0}, xi = 48)
        /* loaded from: classes3.dex */
        public static final class Clear extends Step {
            private final List<Integer> cells;
            private final int gained;
            private final int total;

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Clear copy$default(Clear clear, List list, int i, int i2, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    list = clear.cells;
                }
                if ((i3 & 2) != 0) {
                    i = clear.total;
                }
                if ((i3 & 4) != 0) {
                    i2 = clear.gained;
                }
                return clear.copy(list, i, i2);
            }

            public final List<Integer> component1() {
                return this.cells;
            }

            public final int component2() {
                return this.total;
            }

            public final int component3() {
                return this.gained;
            }

            public final Clear copy(List<Integer> cells, int i, int i2) {
                Intrinsics.checkNotNullParameter(cells, "cells");
                return new Clear(cells, i, i2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Clear) {
                    Clear clear = (Clear) obj;
                    return Intrinsics.areEqual(this.cells, clear.cells) && this.total == clear.total && this.gained == clear.gained;
                }
                return false;
            }

            public int hashCode() {
                return (((this.cells.hashCode() * 31) + this.total) * 31) + this.gained;
            }

            public String toString() {
                List<Integer> list = this.cells;
                int i = this.total;
                return "Clear(cells=" + list + ", total=" + i + ", gained=" + this.gained + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Clear(List<Integer> cells, int total, int gained) {
                super(null);
                Intrinsics.checkNotNullParameter(cells, "cells");
                this.cells = cells;
                this.total = total;
                this.gained = gained;
            }

            public final List<Integer> getCells() {
                return this.cells;
            }

            public final int getGained() {
                return this.gained;
            }

            public final int getTotal() {
                return this.total;
            }
        }

        /* compiled from: GameEngine.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003HÆ\u0003J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0013"}, d2 = {"Lcom/youwhoop/funnyballs/GameEngine$Step$Spawn;", "Lcom/youwhoop/funnyballs/GameEngine$Step;", "cell", "", "color", "(II)V", "getCell", "()I", "getColor", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", "", "app_debug"}, k = 1, mv = {1, GameEngine.N, 0}, xi = 48)
        /* loaded from: classes3.dex */
        public static final class Spawn extends Step {
            private final int cell;
            private final int color;

            public static /* synthetic */ Spawn copy$default(Spawn spawn, int i, int i2, int i3, Object obj) {
                if ((i3 & 1) != 0) {
                    i = spawn.cell;
                }
                if ((i3 & 2) != 0) {
                    i2 = spawn.color;
                }
                return spawn.copy(i, i2);
            }

            public final int component1() {
                return this.cell;
            }

            public final int component2() {
                return this.color;
            }

            public final Spawn copy(int i, int i2) {
                return new Spawn(i, i2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof Spawn) {
                    Spawn spawn = (Spawn) obj;
                    return this.cell == spawn.cell && this.color == spawn.color;
                }
                return false;
            }

            public int hashCode() {
                return (this.cell * 31) + this.color;
            }

            public String toString() {
                int i = this.cell;
                return "Spawn(cell=" + i + ", color=" + this.color + ")";
            }

            public Spawn(int cell, int color) {
                super(null);
                this.cell = cell;
                this.color = color;
            }

            public final int getCell() {
                return this.cell;
            }

            public final int getColor() {
                return this.color;
            }
        }

        /* compiled from: GameEngine.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/youwhoop/funnyballs/GameEngine$Step$Preview;", "Lcom/youwhoop/funnyballs/GameEngine$Step;", "colors", "", "([I)V", "getColors", "()[I", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"}, k = 1, mv = {1, GameEngine.N, 0}, xi = 48)
        /* loaded from: classes3.dex */
        public static final class Preview extends Step {
            private final int[] colors;

            public static /* synthetic */ Preview copy$default(Preview preview, int[] iArr, int i, Object obj) {
                if ((i & 1) != 0) {
                    iArr = preview.colors;
                }
                return preview.copy(iArr);
            }

            public final int[] component1() {
                return this.colors;
            }

            public final Preview copy(int[] colors) {
                Intrinsics.checkNotNullParameter(colors, "colors");
                return new Preview(colors);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Preview) && Intrinsics.areEqual(this.colors, ((Preview) obj).colors);
            }

            public int hashCode() {
                return Arrays.hashCode(this.colors);
            }

            public String toString() {
                return "Preview(colors=" + Arrays.toString(this.colors) + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Preview(int[] colors) {
                super(null);
                Intrinsics.checkNotNullParameter(colors, "colors");
                this.colors = colors;
            }

            public final int[] getColors() {
                return this.colors;
            }
        }

        /* compiled from: GameEngine.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lcom/youwhoop/funnyballs/GameEngine$Step$Over;", "Lcom/youwhoop/funnyballs/GameEngine$Step;", "()V", "app_debug"}, k = 1, mv = {1, GameEngine.N, 0}, xi = 48)
        /* loaded from: classes3.dex */
        public static final class Over extends Step {
            public static final Over INSTANCE = new Over();

            private Over() {
                super(null);
            }
        }
    }

    public final int[][] getBoard() {
        return this.board;
    }

    public final int getVacant() {
        return this.vacant;
    }

    public final int getScore() {
        return this.score;
    }

    public final boolean getGameOver() {
        return this.gameOver;
    }

    public final int getDifficulty() {
        return this.difficulty;
    }

    public final void setDifficulty(int i) {
        this.difficulty = i;
    }

    public final int[] getPreview() {
        return this.preview;
    }

    public final int getSelRow() {
        return this.selRow;
    }

    public final int getSelCol() {
        return this.selCol;
    }

    public final Set<Integer> getReachable() {
        return this.reachable;
    }

    public final boolean getHasSelection() {
        return this.selRow >= 0;
    }

    public final boolean getBusy() {
        return !this.queue.isEmpty();
    }

    public final void newGame() {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                this.board[r][c] = 0;
            }
        }
        this.vacant = 81;
        this.score = 0;
        this.gameOver = false;
        this.queue.clear();
        this.spawnLeft = 0;
        this.needPreview = false;
        clearSelection();
        int placed = 0;
        while (placed < 5) {
            int r2 = this.rnd.nextInt(9);
            int c2 = this.rnd.nextInt(9);
            if (this.board[r2][c2] == 0) {
                this.board[r2][c2] = nextColor();
                this.vacant--;
                placed++;
            }
        }
        refreshPreview();
    }

    private final void refreshPreview() {
        for (int i = 0; i < 3; i++) {
            this.preview[i] = nextColor();
        }
    }

    private final int nextColor() {
        if (this.rnd.nextInt(this.difficulty) == 0) {
            return 8;
        }
        return this.rnd.nextInt(7) + 1;
    }

    public final int colorAt(int r, int c) {
        return this.board[r][c];
    }

    public final boolean select(int r, int c) {
        if (this.gameOver || getBusy() || this.board[r][c] == 0) {
            return false;
        }
        this.selRow = r;
        this.selCol = c;
        this.reachable = computeReachable(r, c);
        return true;
    }

    public final void clearSelection() {
        this.selRow = -1;
        this.selCol = -1;
        this.reachable = SetsKt.emptySet();
    }

    private final int idx(int r, int c) {
        return (r * 9) + c;
    }

    private final int rowOf(int i) {
        return i / 9;
    }

    private final int colOf(int i) {
        return i % 9;
    }

    private final boolean inBoard(int r, int c) {
        if (r >= 0 && r < 9) {
            if (c >= 0 && c < 9) {
                return true;
            }
        }
        return false;
    }

    private final Set<Integer> computeReachable(int sr, int sc) {
        int[][] iArr;
        boolean[][] seen = new boolean[9][9];
        for (int i = 0; i < 9; i++) {
            seen[i] = new boolean[9];
        }
        HashSet out = new HashSet();
        ArrayDeque q = new ArrayDeque();
        q.add(Integer.valueOf(idx(sr, sc)));
        seen[sr][sc] = true;
        while (!q.isEmpty()) {
            int cur = ((Number) q.removeFirst()).intValue();
            int r = rowOf(cur);
            int c = colOf(cur);
            for (int[] d : DIRS) {
                int nr = d[0] + r;
                int nc = d[1] + c;
                if (inBoard(nr, nc) && !seen[nr][nc] && this.board[nr][nc] == 0) {
                    seen[nr][nc] = true;
                    out.add(Integer.valueOf(idx(nr, nc)));
                    q.add(Integer.valueOf(idx(nr, nc)));
                }
            }
        }
        return out;
    }

    private final List<Integer> pathTo(int tr, int tc) {
        int start;
        int goal;
        boolean[][] seen;
        int cur;
        if (getHasSelection() && (start = idx(this.selRow, this.selCol)) != (goal = idx(tr, tc))) {
            HashMap prev = new HashMap();
            boolean[][] zArr = new boolean[9][9];
            int nr = 0;
            for (int i = 0; i < 9; i++) {
                zArr[i] = new boolean[9];
            }
            boolean[][] seen2 = zArr;
            ArrayDeque q = new ArrayDeque();
            q.add(Integer.valueOf(start));
            char c = 1;
            seen2[rowOf(start)][colOf(start)] = true;
            boolean found = false;
            while (!q.isEmpty() && !found) {
                int cur2 = ((Number) q.removeFirst()).intValue();
                int r = rowOf(cur2);
                int c2 = colOf(cur2);
                int[][] iArr = DIRS;
                int length = iArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        nr = 0;
                        c = 1;
                        break;
                    }
                    int[] d = iArr[i2];
                    int nr2 = r + d[nr];
                    int nc = c2 + d[c];
                    if (!inBoard(nr2, nc)) {
                        seen = seen2;
                        cur = cur2;
                    } else if (seen2[nr2][nc]) {
                        seen = seen2;
                        cur = cur2;
                    } else if (this.board[nr2][nc] != 0) {
                        seen = seen2;
                        cur = cur2;
                    } else {
                        seen2[nr2][nc] = true;
                        seen = seen2;
                        cur = cur2;
                        prev.put(Integer.valueOf(idx(nr2, nc)), Integer.valueOf(cur2));
                        if (idx(nr2, nc) == goal) {
                            found = true;
                            seen2 = seen;
                            nr = 0;
                            c = 1;
                            break;
                        }
                        q.add(Integer.valueOf(idx(nr2, nc)));
                    }
                    i2++;
                    seen2 = seen;
                    cur2 = cur;
                    nr = 0;
                    c = 1;
                }
            }
            if (found) {
                ArrayList path = new ArrayList();
                int cur3 = goal;
                while (cur3 != start) {
                    path.add(Integer.valueOf(cur3));
                    Integer num = (Integer) prev.get(Integer.valueOf(cur3));
                    if (num == null) {
                        return null;
                    }
                    cur3 = num.intValue();
                }
                path.add(Integer.valueOf(start));
                CollectionsKt.reverse(path);
                return path;
            }
            return null;
        }
        return null;
    }

    public final List<Integer> pathTo(int cell) {
        return pathTo(cell / 9, cell % 9);
    }

    public final boolean requestMove(int tr, int tc) {
        List path;
        if (this.gameOver || getBusy() || !getHasSelection() || (path = pathTo(tr, tc)) == null) {
            return false;
        }
        this.queue.add(new Step.Move(idx(this.selRow, this.selCol), path, idx(tr, tc)));
        clearSelection();
        return true;
    }

    public final Step tick() {
        Step step = this.queue.removeFirstOrNull();
        if (step == null) {
            return null;
        }
        if (step instanceof Step.Move) {
            int color = this.board[rowOf(((Step.Move) step).getFrom())][colOf(((Step.Move) step).getFrom())];
            this.board[rowOf(((Step.Move) step).getFrom())][colOf(((Step.Move) step).getFrom())] = 0;
            this.board[rowOf(((Step.Move) step).getTo())][colOf(((Step.Move) step).getTo())] = color;
            resolveAt(rowOf(((Step.Move) step).getTo()), colOf(((Step.Move) step).getTo()), false);
        } else if (step instanceof Step.Clear) {
            for (Integer num : ((Step.Clear) step).getCells()) {
                int cell = num.intValue();
                this.board[rowOf(cell)][colOf(cell)] = 0;
            }
            this.vacant += ((Step.Clear) step).getCells().size();
            this.score += ((Step.Clear) step).getGained();
            afterStep();
        } else if (step instanceof Step.Spawn) {
            if (this.board[rowOf(((Step.Spawn) step).getCell())][colOf(((Step.Spawn) step).getCell())] == 0) {
                this.board[rowOf(((Step.Spawn) step).getCell())][colOf(((Step.Spawn) step).getCell())] = ((Step.Spawn) step).getColor();
                this.vacant--;
                resolveAt(rowOf(((Step.Spawn) step).getCell()), colOf(((Step.Spawn) step).getCell()), true);
            }
            afterStep();
        } else if (step instanceof Step.Preview) {
            for (int i = 0; i < 3; i++) {
                this.preview[i] = ((Step.Preview) step).getColors()[i];
            }
        } else if (Intrinsics.areEqual(step, Step.Over.INSTANCE)) {
            this.gameOver = true;
        }
        return step;
    }

    private final void afterStep() {
        if (this.spawnLeft > 0) {
            pushNextSpawn();
        } else if (this.needPreview) {
            this.needPreview = false;
            ArrayDeque<Step> arrayDeque = this.queue;
            int[] iArr = new int[3];
            for (int i = 0; i < 3; i++) {
                iArr[i] = nextColor();
            }
            arrayDeque.add(new Step.Preview(iArr));
        }
    }

    private final void beginSpawn() {
        if (this.vacant < 3) {
            this.queue.add(Step.Over.INSTANCE);
            return;
        }
        int[] iArr = new int[3];
        for (int i = 0; i < 3; i++) {
            Integer valueOf = Integer.valueOf(this.preview[i]);
            int it = valueOf.intValue();
            boolean z = true;
            if (!((1 > it || it >= 9) ? false : false)) {
                valueOf = null;
            }
            iArr[i] = valueOf != null ? valueOf.intValue() : nextColor();
        }
        this.spawnColors = iArr;
        this.spawnLeft = 3;
        pushNextSpawn();
    }

    private final void pushNextSpawn() {
        if (this.spawnLeft <= 0) {
            return;
        }
        Integer cell = randomEmptyCell();
        if (cell == null) {
            this.spawnLeft = 0;
            this.queue.add(Step.Over.INSTANCE);
            return;
        }
        int i = 3 - this.spawnLeft;
        this.spawnLeft--;
        this.queue.add(new Step.Spawn(cell.intValue(), this.spawnColors[i]));
        if (this.spawnLeft == 0) {
            this.needPreview = true;
        }
    }

    private final void resolveAt(int r, int c, boolean fromSpawn) {
        int color = this.board[r][c];
        if (color == 0) {
            return;
        }
        int[] remove = new int[9];
        int[] magicNum = new int[9];
        int[] magicColor = new int[9];
        int i = 8;
        char c2 = 0;
        if (color != 8) {
            for (int i2 = 0; i2 < 8; i2++) {
                int dr = AXIS[i2][0];
                int dc = AXIS[i2][1];
                int n = 0;
                int rr = r + dr;
                for (int cc = c + dc; inBoard(rr, cc) && (this.board[rr][cc] == color || this.board[rr][cc] == 8); cc += dc) {
                    n++;
                    rr += dr;
                }
                remove[i2 + 1] = n;
            }
        } else {
            int i3 = 0;
            while (i3 < 8) {
                int dr2 = AXIS[i3][c2];
                int dc2 = AXIS[i3][1];
                int nMagic = 0;
                int rr2 = r + dr2;
                int cc2 = c + dc2;
                while (inBoard(rr2, cc2) && this.board[rr2][cc2] == 8) {
                    nMagic++;
                    rr2 += dr2;
                    cc2 += dc2;
                }
                magicNum[i3 + 1] = nMagic;
                int target = inBoard(rr2, cc2) ? this.board[rr2][cc2] : 0;
                magicColor[i3 + 1] = target;
                int n2 = 0;
                while (inBoard(rr2, cc2) && this.board[rr2][cc2] != 0 && (this.board[rr2][cc2] == 8 || this.board[rr2][cc2] == target)) {
                    n2++;
                    rr2 += dr2;
                    cc2 += dc2;
                }
                remove[i3 + 1] = n2;
                i3++;
                c2 = 0;
            }
            magicDeal(remove, magicNum, magicColor);
        }
        ArrayList groups = new ArrayList();
        int[] iArr = {1, 3, 5, 7};
        int total = 0;
        int total2 = 0;
        while (total2 < 4) {
            int p = iArr[total2];
            int sum = remove[p] + remove[p + 1];
            boolean ok = color != i ? sum >= 4 : sum != 0;
            if (ok) {
                groups.add(Integer.valueOf(p));
                if (sum >= 4) {
                    total += sum;
                }
            }
            total2++;
            i = 8;
        }
        if (groups.isEmpty()) {
            if (!fromSpawn) {
                beginSpawn();
                return;
            }
            return;
        }
        ArrayList cells = new ArrayList();
        cells.add(Integer.valueOf(idx(r, c)));
        Iterator it = groups.iterator();
        while (it.hasNext()) {
            Integer p2 = (Integer) it.next();
            int i4 = AXIS[p2.intValue() - 1][0];
            int i5 = AXIS[p2.intValue() - 1][1];
            Intrinsics.checkNotNull(p2);
            ArrayList cells2 = cells;
            addRay(cells, r, c, i4, i5, remove[p2.intValue()]);
            addRay(cells2, r, c, AXIS[p2.intValue()][0], AXIS[p2.intValue()][1], remove[p2.intValue() + 1]);
            cells = cells2;
        }
        List uniq = CollectionsKt.distinct(cells);
        int counted = total >= 4 ? total : 4;
        int gained = ((counted - 4) * 5) + 10;
        this.queue.add(new Step.Clear(uniq, counted, gained));
    }

    private final void addRay(List<Integer> list, int r, int c, int dr, int dc, int count) {
        int rr = r + dr;
        int cc = c + dc;
        for (int i = 0; i < count && inBoard(rr, cc); i++) {
            list.add(Integer.valueOf(idx(rr, cc)));
            rr += dr;
            cc += dc;
        }
    }

    private final void magicDeal(int[] remove, int[] magicNum, int[] magicColor) {
        for (int i = 1; i < 8; i += 2) {
            int mn = magicNum[i] + magicNum[i + 1];
            int colA = magicColor[i];
            int colB = magicColor[i + 1];
            int rA = remove[i];
            int rB = remove[i + 1];
            if (mn >= 4) {
                remove[i] = magicNum[i] + rA;
                remove[i + 1] = magicNum[i + 1] + rB;
            } else if (colA != colB || colA == 0 || mn + rA + rB < 4) {
                if (mn + rA < 4 || mn + rB < 4) {
                    if (mn + rA >= 4 || mn + rB < 4) {
                        if (mn + rA >= 4 && mn + rB < 4) {
                            remove[i] = magicNum[i] + rA;
                            remove[i + 1] = magicNum[i + 1];
                        } else {
                            remove[i] = 0;
                            remove[i + 1] = 0;
                        }
                    } else {
                        remove[i] = magicNum[i];
                        remove[i + 1] = magicNum[i + 1] + rB;
                    }
                } else {
                    remove[i] = magicNum[i] + rA;
                    remove[i + 1] = magicNum[i + 1] + rB;
                }
            } else {
                remove[i] = magicNum[i] + rA;
                remove[i + 1] = magicNum[i + 1] + rB;
            }
        }
    }

    private final Integer randomEmptyCell() {
        if (this.vacant <= 0) {
            return null;
        }
        ArrayList empties = new ArrayList(this.vacant);
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (this.board[r][c] == 0) {
                    empties.add(Integer.valueOf(idx(r, c)));
                }
            }
        }
        if (empties.isEmpty()) {
            return null;
        }
        return (Integer) empties.get(this.rnd.nextInt(empties.size()));
    }
}

package com.youwhoop.funnyballs;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import com.youwhoop.funnyballs.GameEngine;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.KotlinVersion;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
/* compiled from: GameView.kt */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u0000 \u0092\u00012\u00020\u0001:\u0006\u0091\u0001\u0092\u0001\u0093\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010K\u001a\u00020\u00132\u0006\u0010L\u001a\u00020\bH\u0002J \u0010M\u001a\u00020\b2\u0006\u0010N\u001a\u00020\b2\u0006\u0010O\u001a\u00020\b2\u0006\u0010P\u001a\u00020\u0013H\u0002J\u0010\u0010Q\u001a\u00020\u00132\u0006\u0010R\u001a\u00020\bH\u0002J\u0010\u0010S\u001a\u00020\u00132\u0006\u0010T\u001a\u00020\bH\u0002J\b\u0010U\u001a\u00020\u001fH\u0002J8\u0010V\u001a\u00020W2\u0006\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020\u00132\u0006\u0010[\u001a\u00020\u00132\u0006\u0010\\\u001a\u00020\u00132\u0006\u0010]\u001a\u00020\u00132\u0006\u0010^\u001a\u00020\bH\u0002J@\u0010_\u001a\u00020W2\u0006\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020\u00132\u0006\u0010[\u001a\u00020\u00132\u0006\u0010`\u001a\u00020\b2\u0006\u0010a\u001a\u00020\u00162\u0006\u0010b\u001a\u00020\u00132\u0006\u0010c\u001a\u00020\u0013H\u0002J\u0018\u0010d\u001a\u00020W2\u0006\u0010X\u001a\u00020Y2\u0006\u0010e\u001a\u000201H\u0002J\u0010\u0010f\u001a\u00020W2\u0006\u0010X\u001a\u00020YH\u0002J\u0018\u0010g\u001a\u00020W2\u0006\u0010X\u001a\u00020Y2\u0006\u0010e\u001a\u000201H\u0002J\u0010\u0010h\u001a\u00020W2\u0006\u0010X\u001a\u00020YH\u0002J\u0010\u0010i\u001a\u00020W2\u0006\u0010X\u001a\u00020YH\u0002J\u0018\u0010j\u001a\u00020W2\u0006\u0010X\u001a\u00020Y2\u0006\u0010e\u001a\u000201H\u0002J\u0010\u0010k\u001a\u00020W2\u0006\u0010X\u001a\u00020YH\u0002J\u0018\u0010l\u001a\u00020W2\u0006\u0010X\u001a\u00020Y2\u0006\u0010m\u001a\u00020\bH\u0002J0\u0010n\u001a\u00020W2\u0006\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020\u00132\u0006\u0010[\u001a\u00020\u00132\u0006\u0010o\u001a\u00020\u00132\u0006\u0010^\u001a\u00020\bH\u0002J0\u0010p\u001a\u00020W2\u0006\u0010X\u001a\u00020Y2\u0006\u0010q\u001a\u00020\u00132\u0006\u0010r\u001a\u00020\b2\u0006\u0010s\u001a\u00020\u00162\u0006\u0010t\u001a\u00020\u0019H\u0002J\u0010\u0010u\u001a\u00020W2\u0006\u0010X\u001a\u00020YH\u0002J\u0016\u0010v\u001a\u00020\u00162\u0006\u0010w\u001a\u00020\b2\u0006\u0010x\u001a\u00020yJ\u0010\u0010z\u001a\u00020B2\u0006\u0010{\u001a\u00020\u001fH\u0002J\u0018\u0010|\u001a\u00020W2\u0006\u0010}\u001a\u00020\u00132\u0006\u0010q\u001a\u00020\u0013H\u0002J\u0010\u0010~\u001a\u00020W2\u0006\u0010X\u001a\u00020YH\u0014J\u0011\u0010\u007f\u001a\u00020\u00162\u0007\u0010x\u001a\u00030\u0080\u0001H\u0016J-\u0010\u0081\u0001\u001a\u00020W2\u0007\u0010\u0082\u0001\u001a\u00020\b2\u0007\u0010\u0083\u0001\u001a\u00020\b2\u0007\u0010\u0084\u0001\u001a\u00020\b2\u0007\u0010\u0085\u0001\u001a\u00020\bH\u0014J\u0012\u0010\u0086\u0001\u001a\u00020\u00162\u0007\u0010x\u001a\u00030\u0080\u0001H\u0016J\u001c\u0010\u0087\u0001\u001a\u00020W2\u0006\u0010L\u001a\u00020\b2\t\b\u0002\u0010\u0088\u0001\u001a\u00020\u0013H\u0002J\u0011\u0010\u0089\u0001\u001a\u00020W2\u0006\u0010e\u001a\u000201H\u0002JE\u0010\u008a\u0001\u001a\u00020W2\u0006\u0010X\u001a\u00020Y2\u0006\u0010L\u001a\u00020\b2\u0007\u0010\u008b\u0001\u001a\u00020\u00132\u0006\u0010P\u001a\u00020\u00132\u0006\u0010T\u001a\u00020\u00132\u0007\u0010\u008c\u0001\u001a\u00020\u00132\b\b\u0002\u0010c\u001a\u00020\bH\u0002J<\u0010\u008d\u0001\u001a\u00020W2\u0006\u0010X\u001a\u00020Y2\u0006\u0010L\u001a\u00020\b2\u0006\u0010}\u001a\u00020\u00132\u0006\u0010q\u001a\u00020\u00132\u0007\u0010\u0083\u0001\u001a\u00020\u00132\b\b\u0002\u0010c\u001a\u00020\bH\u0002J\u001b\u0010\u008e\u0001\u001a\u00020W2\u0007\u0010\u008f\u0001\u001a\u00020\u00132\u0007\u0010\u0090\u0001\u001a\u00020\u0013H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u00104\u001a\b\u0012\u0004\u0012\u00020\u00190\fX\u0082\u0004¢\u0006\u0004\n\u0002\u00105R\u000e\u00106\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020<X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010=\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u0002010>j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u000201`?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020BX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020BX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020BX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020BX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010G\u001a\u001e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r0>j\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r`?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0094\u0001"}, d2 = {"Lcom/youwhoop/funnyballs/GameView;", "Landroid/view/View;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "acIds", "", "bestScore", "", "bmp", "Landroid/graphics/Paint;", "bodies", "", "Landroid/graphics/Bitmap;", "[Landroid/graphics/Bitmap;", "boomAnim", "Lcom/youwhoop/funnyballs/GameView$BoomAnim;", "dialog", "downX", "", "downY", "dragged", "", "dsIds", "dst", "Landroid/graphics/RectF;", "engine", "Lcom/youwhoop/funnyballs/GameEngine;", "eyeActive", "fill", "heroName", "", "hitBtn1", "hitBtn2", "hitBtn3", "hitDlgStart", "hitRow1", "hitRow2", "hitVol", "hoverC", "hoverR", "kx", "ky", "moveAnim", "Lcom/youwhoop/funnyballs/GameView$MoveAnim;", "moveIds", "muted", "mvIndex", "nextStepAt", "", "path", "Landroid/graphics/Path;", "radioRects", "[Landroid/graphics/RectF;", "sAppear", "sBtn", "sCongrats", "sSorry", "showPath", "soundPool", "Landroid/media/SoundPool;", "spawnAt", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "stroke", "tfHei", "Landroid/graphics/Typeface;", "tfKai", "tfSong", "tfXinwei", "txt", "ui", "uiIds", "vh", "vw", "aspectOf", "id", "blend", "base", "other", "t", "cellCx", "c", "cellCy", "r", "diffName", "drawAwakeFace", "", "canvas", "Landroid/graphics/Canvas;", "cx", "cy", "ax", "ay", "a", "drawBall", "colorIdx", "awake", "scale", "alpha", "drawBalls", "now", "drawBoard", "drawBooms", "drawDialog", "drawHeader", "drawMoveGhost", "drawPanel", "drawPathHint", "target", "drawSleepFace", "d", "drawSwitchRow", "y", "labelId", "on", "out", "drawWindowButtons", "handleKey", "keyCode", "event", "Landroid/view/KeyEvent;", "loadFont", "name", "onClick", "x", "onDraw", "onGenericMotionEvent", "Landroid/view/MotionEvent;", "onSizeChanged", "w", "h", "oldw", "oldh", "onTouchEvent", "play", "vol", "pump", "sprite", "l", "b", "spriteTL", "updateHover", "sxp", "syp", "BoomAnim", "Companion", "MoveAnim", "app_debug"}, k = 1, mv = {1, GameEngine.N, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class GameView extends View {
    private static final float ACE_L = 76.9f;
    private static final float BALL_D = 33.0f;
    private static final int BG = -26317;
    private static final float BOARD_S = 360.0f;
    private static final float BOARD_X = 60.0f;
    private static final float BOARD_Y = 60.0f;
    private static final float BTN1_B = 337.8f;
    private static final float BTN1_T = 311.8f;
    private static final float BTN2_B = 379.6f;
    private static final float BTN2_T = 349.6f;
    private static final float BTN3_B = 419.3f;
    private static final float BTN3_T = 389.3f;
    private static final float BTN_L = 448.3f;
    private static final float BTN_R = 563.3f;
    private static final float CELL = 40.0f;
    private static final int CELL_A = -16777216;
    private static final int CELL_B = -13421773;
    public static final Companion Companion = new Companion(null);
    private static final float DIFF_BASE = 300.0f;
    private static final float DIFF_CX = 527.9f;
    private static final float DIFF_LBL_H = 10.5f;
    private static final float DIFF_LBL_L = 456.2f;
    private static final float DIFF_LBL_T = 261.4f;
    private static final float DIFF_LBL_W = 47.6f;
    private static final float DLG1_L = 99.5f;
    private static final float DLG1_T = 139.5f;
    private static final float DLG_L = 60.0f;
    private static final float DLG_S = 360.0f;
    private static final float DLG_T = 60.0f;
    private static final int EMPTY = 0;
    private static final float HDR_BASE = 60.0f;
    private static final float HDR_H = 15.0f;
    private static final float HDR_T = 43.0f;
    private static final float KNOB_H = 22.0f;
    private static final float KNOB_W = 8.0f;
    private static final float KNOB_Y = 229.6f;
    private static final int MAGIC = 8;
    private static final float NAME_X = 126.0f;
    private static final float NUM_BASE = 136.0f;
    private static final float NUM_L = 461.6f;
    private static final float PRV_H = 40.0f;
    private static final float PRV_L = 447.9f;
    private static final float PRV_T = 140.2f;
    private static final float PRV_W = 120.0f;
    private static final float REC_L = 250.0f;
    private static final float ROW1_T = 188.7f;
    private static final float ROW2_T = 211.2f;
    private static final float ROW_CHK = 13.5f;
    private static final float ROW_CHK_DX = 1.5f;
    private static final float ROW_CHK_DY = 1.3f;
    private static final float ROW_H = 16.8f;
    private static final float ROW_L = 454.9f;
    private static final float ROW_TXT_DX = 15.0f;
    private static final float ROW_TXT_DY = 0.5f;
    private static final float ROW_TXT_H = 10.5f;
    private static final float ROW_W = 115.0f;
    private static final float SCORE_H = 27.6f;
    private static final float SCORE_L = 442.2f;
    private static final float SCORE_T = 67.8f;
    private static final float SCORE_W = 90.5f;
    private static final float SCORE_X = 348.0f;
    private static final float SH = 480.0f;
    private static final float SND_L = 456.9f;
    private static final float SND_T = 233.7f;
    private static final float SW = 640.0f;
    private static final int TEXT_DARK = -7667712;
    private static final int TEXT_GOLD = -5811;
    private static final float TRACK_H = 8.6f;
    private static final float TRACK_L = 481.2f;
    private static final float TRACK_T = 236.6f;
    private static final float TRACK_W = 90.0f;
    private final int[] acIds;
    private int bestScore;
    private final Paint bmp;
    private final Bitmap[] bodies;
    private BoomAnim boomAnim;
    private int dialog;
    private float downX;
    private float downY;
    private boolean dragged;
    private final int[] dsIds;
    private final RectF dst;
    private final GameEngine engine;
    private boolean eyeActive = true;
    private final Paint fill;
    private String heroName;
    private final RectF hitBtn1;
    private final RectF hitBtn2;
    private final RectF hitBtn3;
    private final RectF hitWinX;
    private final RectF hitDlgStart;
    private final RectF hitRow1;
    private final RectF hitRow2;
    private final RectF hitVol;
    private int hoverC;
    private int hoverR;
    private boolean pointerActive;
    private float pointerX;
    private float pointerY;
    private float kx;
    private float ky;
    private MoveAnim moveAnim;
    private final int[] moveIds;
    private boolean muted;
    private int mvIndex;
    private long nextStepAt;
    private final Path path;
    private final RectF[] radioRects;
    private final int sAppear;
    private final int sBtn;
    private final int sCongrats;
    private final int sSorry;
    private boolean showPath;
    private final SoundPool soundPool;
    private final HashMap<Integer, Long> spawnAt;
    private final Paint stroke;
    private final Typeface tfHei;
    private final Typeface tfKai;
    private final Typeface tfSong;
    private final Typeface tfXinwei;
    private final Paint txt;
    private final HashMap<Integer, Bitmap> ui;
    private final int[] uiIds;
    private int vh;
    private int vw;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameView(Context context) {
        super(context);
        int[] iArr;
        Intrinsics.checkNotNullParameter(context, "context");
        this.engine = new GameEngine(null, 1, null);
        this.kx = 1.0f;
        this.ky = 1.0f;
        this.showPath = true;
        this.bestScore = 100;
        this.heroName = "无敌";
        this.hoverR = -1;
        this.hoverC = -1;
        this.spawnAt = new HashMap<>();
        this.bodies = new Bitmap[9];
        this.ui = new HashMap<>();
        this.uiIds = new int[]{R.drawable.ui_score, R.drawable.ui_ace, R.drawable.ui_record, R.drawable.ui_btn_heroes, R.drawable.ui_btn_help, R.drawable.ui_btn_exit, R.drawable.ui_btn_start, R.drawable.ui_chk_eyes, R.drawable.ui_chk_path, R.drawable.ui_lbl_difficulty, R.drawable.ui_dlg_over, R.drawable.ui_dlg_pick, R.drawable.ui_dlg_diff, R.drawable.ui_btn_close, R.drawable.ui_btn_done, R.drawable.ui_congrats, R.drawable.ui_checkbox, R.drawable.ui_tick, R.drawable.ui_speaker, R.drawable.ui_waves, R.drawable.ui_track, R.drawable.ui_knob, R.drawable.ui_arc, R.drawable.ui_crescent, R.drawable.ui_pupil, R.drawable.ui_glow, R.drawable.ui_panel, R.drawable.ui_list_bg, R.drawable.ui_row_plate, R.drawable.ui_dlg_panel, R.drawable.ui_dlg_line, R.drawable.ui_dlg_title, R.drawable.ui_dlg_chk, R.drawable.ui_dlg_tick, R.drawable.ui_win_plate, R.drawable.ui_win_bar, R.drawable.ui_win_x};
        Paint $this$bmp_u24lambda_u240 = new Paint(1);
        $this$bmp_u24lambda_u240.setFilterBitmap(true);
        this.bmp = $this$bmp_u24lambda_u240;
        this.fill = new Paint(1);
        Paint $this$stroke_u24lambda_u241 = new Paint(1);
        $this$stroke_u24lambda_u241.setStyle(Paint.Style.STROKE);
        this.stroke = $this$stroke_u24lambda_u241;
        this.txt = new Paint(1);
        this.dst = new RectF();
        this.path = new Path();
        this.hitRow1 = new RectF();
        this.hitRow2 = new RectF();
        this.hitVol = new RectF();
        this.hitBtn1 = new RectF();
        this.hitBtn2 = new RectF();
        this.hitBtn3 = new RectF();
        this.hitWinX = new RectF();
        this.hitDlgStart = new RectF();
        RectF[] rectFArr = new RectF[3];
        for (int i = 0; i < 3; i++) {
            rectFArr[i] = new RectF();
        }
        this.radioRects = rectFArr;
        SoundPool build = new SoundPool.Builder().setMaxStreams(8).setAudioAttributes(new AudioAttributes.Builder().setUsage(14).setContentType(4).build()).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        this.soundPool = build;
        this.moveIds = new int[6];
        this.dsIds = new int[6];
        this.acIds = new int[6];
        this.engine.newGame();
        setBackgroundColor(BG);
        setFocusable(true);
        setFocusableInTouchMode(true);
        this.tfXinwei = loadFont("fonts/xinwei.ttf");
        this.tfSong = loadFont("fonts/song.ttf");
        this.tfHei = loadFont("fonts/hei.ttf");
        this.tfKai = loadFont("fonts/kai.ttf");
        this.sAppear = this.soundPool.load(context, R.raw.appear, 1);
        this.sSorry = this.soundPool.load(context, R.raw.sorry, 1);
        this.sCongrats = this.soundPool.load(context, R.raw.congrats, 1);
        this.sBtn = this.soundPool.load(context, R.raw.btn, 1);
        int[] mv = {R.raw.mv0, R.raw.mv1, R.raw.mv2, R.raw.mv3, R.raw.mv4, R.raw.mv5};
        int[] ds = {R.raw.ds0, R.raw.ds1, R.raw.ds2, R.raw.ds3, R.raw.ds4, R.raw.ds5};
        int[] ac = {R.raw.ac0, R.raw.ac1, R.raw.ac2, R.raw.ac3, R.raw.ac4, R.raw.ac5};
        BitmapFactory.Options opts = new BitmapFactory.Options();
        opts.inScaled = false;
        opts.inPreferredConfig = Bitmap.Config.ARGB_8888;
        int[] ballIds = {R.drawable.ball_1, R.drawable.ball_2, R.drawable.ball_3, R.drawable.ball_4, R.drawable.ball_5, R.drawable.ball_6, R.drawable.ball_7, R.drawable.ball_8};
        int length = ballIds.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.bodies[i2 + 1] = BitmapFactory.decodeResource(getResources(), ballIds[i2], opts);
        }
        for (int id : this.uiIds) {
            Bitmap b = BitmapFactory.decodeResource(getResources(), id, opts);
            if (b != null) {
                this.ui.put(Integer.valueOf(id), b);
            }
        }
        for (int i3 = 0; i3 < 6; i3++) {
            this.moveIds[i3] = this.soundPool.load(context, mv[i3], 1);
            this.dsIds[i3] = this.soundPool.load(context, ds[i3], 1);
            this.acIds[i3] = this.soundPool.load(context, ac[i3], 1);
        }
    }

    /* compiled from: GameView.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\bD\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00104\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00106\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00107\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00108\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u00109\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010;\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010A\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010E\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010G\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010I\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006K"}, d2 = {"Lcom/youwhoop/funnyballs/GameView$Companion;", "", "()V", "ACE_L", "", "BALL_D", "BG", "", "BOARD_S", "BOARD_X", "BOARD_Y", "BTN1_B", "BTN1_T", "BTN2_B", "BTN2_T", "BTN3_B", "BTN3_T", "BTN_L", "BTN_R", "CELL", "CELL_A", "CELL_B", "DIFF_BASE", "DIFF_CX", "DIFF_LBL_H", "DIFF_LBL_L", "DIFF_LBL_T", "DIFF_LBL_W", "DLG1_L", "DLG1_T", "DLG_L", "DLG_S", "DLG_T", "EMPTY", "HDR_BASE", "HDR_H", "HDR_T", "KNOB_H", "KNOB_W", "KNOB_Y", "MAGIC", "NAME_X", "NUM_BASE", "NUM_L", "PRV_H", "PRV_L", "PRV_T", "PRV_W", "REC_L", "ROW1_T", "ROW2_T", "ROW_CHK", "ROW_CHK_DX", "ROW_CHK_DY", "ROW_H", "ROW_L", "ROW_TXT_DX", "ROW_TXT_DY", "ROW_TXT_H", "ROW_W", "SCORE_H", "SCORE_L", "SCORE_T", "SCORE_W", "SCORE_X", "SH", "SND_L", "SND_T", "SW", "TEXT_DARK", "TEXT_GOLD", "TRACK_H", "TRACK_L", "TRACK_T", "TRACK_W", "app_debug"}, k = 1, mv = {1, GameEngine.N, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GameView.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B3\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0002\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/youwhoop/funnyballs/GameView$MoveAnim;", "", "path", "", "", "color", "start", "", "dur", "destCell", "(Ljava/util/List;IJJI)V", "getColor", "()I", "getDestCell", "getDur", "()J", "getPath", "()Ljava/util/List;", "getStart", "app_debug"}, k = 1, mv = {1, GameEngine.N, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class MoveAnim {
        private final int color;
        private final int destCell;
        private final long dur;
        private final List<Integer> path;
        private final long start;

        public MoveAnim(List<Integer> path, int color, long start, long dur, int destCell) {
            Intrinsics.checkNotNullParameter(path, "path");
            this.path = path;
            this.color = color;
            this.start = start;
            this.dur = dur;
            this.destCell = destCell;
        }

        public final int getColor() {
            return this.color;
        }

        public final int getDestCell() {
            return this.destCell;
        }

        public final long getDur() {
            return this.dur;
        }

        public final List<Integer> getPath() {
            return this.path;
        }

        public final long getStart() {
            return this.start;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: GameView.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/youwhoop/funnyballs/GameView$BoomAnim;", "", "cells", "", "colors", "start", "", "dur", "([I[IJJ)V", "getCells", "()[I", "getColors", "getDur", "()J", "getStart", "app_debug"}, k = 1, mv = {1, GameEngine.N, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public static final class BoomAnim {
        private final int[] cells;
        private final int[] colors;
        private final long dur;
        private final long start;

        public BoomAnim(int[] cells, int[] colors, long start, long dur) {
            Intrinsics.checkNotNullParameter(cells, "cells");
            Intrinsics.checkNotNullParameter(colors, "colors");
            this.cells = cells;
            this.colors = colors;
            this.start = start;
            this.dur = dur;
        }

        public final int[] getCells() {
            return this.cells;
        }

        public final int[] getColors() {
            return this.colors;
        }

        public final long getDur() {
            return this.dur;
        }

        public final long getStart() {
            return this.start;
        }
    }

    private final Typeface loadFont(String name) {
        try {
            Typeface createFromAsset = Typeface.createFromAsset(getContext().getAssets(), name);
            Intrinsics.checkNotNull(createFromAsset);
            return createFromAsset;
        } catch (Throwable th) {
            Typeface create = Typeface.create("sans-serif", 1);
            Intrinsics.checkNotNull(create);
            return create;
        }
    }

    static /* synthetic */ void play$default(GameView gameView, int i, float f, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            f = 0.9f;
        }
        gameView.play(i, f);
    }

    private final void play(int id, float vol) {
        if (this.muted || id == 0) {
            return;
        }
        this.soundPool.play(id, vol, vol, 1, 0, 1.0f);
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        this.vw = w;
        this.vh = h;
        this.kx = w / SW;
        this.ky = h / SH;
        if (this.nextStepAt == 0) {
            this.nextStepAt = SystemClock.uptimeMillis() + 300;
        }
    }

    private final float cellCx(int c) {
        return ((c + ROW_TXT_DY) * 40.0f) + 60.0f;
    }

    private final float cellCy(int r) {
        return ((r + ROW_TXT_DY) * 40.0f) + 60.0f;
    }

    static /* synthetic */ void sprite$default(GameView gameView, Canvas canvas, int i, float f, float f2, float f3, float f4, int i2, int i3, Object obj) {
        gameView.sprite(canvas, i, f, f2, f3, f4, (i3 & 64) != 0 ? KotlinVersion.MAX_COMPONENT_VALUE : i2);
    }

    private final void sprite(Canvas canvas, int id, float l, float t, float r, float b, int alpha) {
        Bitmap bm0 = this.ui.get(Integer.valueOf(id));
        if (bm0 == null) {
            return;
        }
        this.dst.set(this.kx * l, this.ky * t, this.kx * r, this.ky * b);
        this.bmp.setAlpha(alpha);
        canvas.drawBitmap(bm0, (Rect) null, this.dst, this.bmp);
        this.bmp.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
    }

    private final float aspectOf(int id) {
        Bitmap bm0 = this.ui.get(Integer.valueOf(id));
        if (bm0 == null) {
            return 1.0f;
        }
        return bm0.getWidth() / bm0.getHeight();
    }

    static /* synthetic */ void spriteTL$default(GameView gameView, Canvas canvas, int i, float f, float f2, float f3, int i2, int i3, Object obj) {
        gameView.spriteTL(canvas, i, f, f2, f3, (i3 & 32) != 0 ? KotlinVersion.MAX_COMPONENT_VALUE : i2);
    }

    private final void spriteTL(Canvas canvas, int id, float x, float y, float h, int alpha) {
        sprite(canvas, id, x, y, x + (aspectOf(id) * h), y + h, alpha);
    }

    private final void pump(long now) {
        if (now < this.nextStepAt) {
            return;
        }
        int[][] pre = new int[9][9];
        for (int i = 0; i < 9; i++) {
            int[] iArr = this.engine.getBoard()[i];
            int[] copyOf = Arrays.copyOf(iArr, iArr.length);
            Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
            pre[i] = copyOf;
        }
        GameEngine.Step step = this.engine.tick();
        if (step == null) {
            return;
        }
        if (step instanceof GameEngine.Step.Move) {
            int color = pre[((GameEngine.Step.Move) step).getFrom() / 9][((GameEngine.Step.Move) step).getFrom() % 9];
            int n = Math.max(1, ((GameEngine.Step.Move) step).getPath().size() - 1);
            long dur = RangesKt.coerceAtLeast(n * 55, 110L);
            this.moveAnim = new MoveAnim(((GameEngine.Step.Move) step).getPath(), color, now, dur, ((GameEngine.Step.Move) step).getTo());
            play(this.moveIds[this.mvIndex % 6], 0.75f);
            this.mvIndex++;
            this.nextStepAt = now + dur + 40;
        } else if (step instanceof GameEngine.Step.Clear) {
            int size = ((GameEngine.Step.Clear) step).getCells().size();
            int[] cells = new int[size];
            for (int i2 = 0; i2 < size; i2++) {
                cells[i2] = ((GameEngine.Step.Clear) step).getCells().get(i2).intValue();
            }
            int length = cells.length;
            int[] colors = new int[length];
            for (int i3 = 0; i3 < length; i3++) {
                colors[i3] = pre[cells[i3] / 9][cells[i3] % 9];
            }
            this.boomAnim = new BoomAnim(cells, colors, now, 300L);
            play$default(this, this.dsIds[this.mvIndex % 6], 0.0f, 2, null);
            if (((GameEngine.Step.Clear) step).getTotal() - 4 > 0) {
                int min = Math.min(3, ((GameEngine.Step.Clear) step).getTotal() - 4);
                for (int k = 0; k < min; k++) {
                    play(this.acIds[k % 6], ROW_TXT_DY);
                }
            }
            this.nextStepAt = now + 220;
        } else if (step instanceof GameEngine.Step.Spawn) {
            this.spawnAt.put(Integer.valueOf(((GameEngine.Step.Spawn) step).getCell()), Long.valueOf(now));
            play(this.sAppear, 0.75f);
            this.nextStepAt = now + 140;
        } else if (step instanceof GameEngine.Step.Preview) {
            this.nextStepAt = now + 10;
        } else if (Intrinsics.areEqual(step, GameEngine.Step.Over.INSTANCE)) {
            this.dialog = 1;
            if (this.engine.getScore() > this.bestScore) {
                this.bestScore = this.engine.getScore();
                this.heroName = "本机";
                play$default(this, this.sCongrats, 0.0f, 2, null);
            } else {
                play$default(this, this.sSorry, 0.0f, 2, null);
            }
            this.nextStepAt = now + 100;
        }
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        long now = SystemClock.uptimeMillis();
        pump(now);
        this.fill.setShader(null);
        this.fill.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
        this.fill.setColor(BG);
        canvas.drawRect(0.0f, 0.0f, this.vw, this.vh, this.fill);
        drawBoard(canvas);
        drawHeader(canvas);
        drawBalls(canvas, now);
        drawMoveGhost(canvas, now);
        drawBooms(canvas, now);
        drawPanel(canvas);
        drawWindowButtons(canvas);
        if (this.dialog != 0) {
            drawDialog(canvas);
        }
        if (now < this.nextStepAt || this.moveAnim != null || this.boomAnim != null || this.engine.getBusy() || (this.eyeActive && activeBallCell() >= 0)) {
            postInvalidateOnAnimation();
        }
    }

    private final void drawBoard(Canvas canvas) {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                this.fill.setColor((r + c) % 2 == 0 ? CELL_A : CELL_B);
                canvas.drawRect(((c * 40.0f) + 60.0f) * this.kx, ((r * 40.0f) + 60.0f) * this.ky, (((c + 1) * 40.0f) + 60.0f) * this.kx, (((r + 1) * 40.0f) + 60.0f) * this.ky, this.fill);
            }
        }
        if (this.showPath && this.engine.getHasSelection()) {
            int i = this.hoverR;
            boolean z = false;
            if (i >= 0 && i < 9) {
                int i2 = this.hoverC;
                if (i2 >= 0 && i2 < 9) {
                    z = true;
                }
                if (z) {
                    int target = (this.hoverR * 9) + this.hoverC;
                    if (this.engine.getReachable().contains(Integer.valueOf(target))) {
                        drawPathHint(canvas, target);
                    }
                }
            }
        }
    }

    private final void drawPathHint(Canvas canvas, int target) {
        List<Integer> p0 = this.engine.pathTo(target);
        if (p0 == null) {
            return;
        }
        this.stroke.setColor(-1327965992);
        this.stroke.setStrokeWidth(Math.max(1.6f, this.kx * 2.0f));
        this.path.reset();
        this.path.moveTo(cellCx(p0.get(0).intValue() % 9) * this.kx, cellCy(p0.get(0).intValue() / 9) * this.ky);
        int size = p0.size();
        for (int i = 1; i < size; i++) {
            this.path.lineTo(cellCx(p0.get(i).intValue() % 9) * this.kx, cellCy(p0.get(i).intValue() / 9) * this.ky);
        }
        canvas.drawPath(this.path, this.stroke);
    }

    private final void drawHeader(Canvas canvas) {
        spriteTL$default(this, canvas, R.drawable.ui_ace, ACE_L, HDR_T, 15.0f, 0, 32, null);
        spriteTL$default(this, canvas, R.drawable.ui_record, REC_L, HDR_T, 15.0f, 0, 32, null);
        this.txt.setTypeface(this.tfXinwei);
        this.txt.setColor(TEXT_DARK);
        this.txt.setTextAlign(Paint.Align.LEFT);
        this.txt.setTextSize(this.ky * KNOB_H);
        canvas.drawText(this.heroName, this.kx * NAME_X, this.ky * 60.0f, this.txt);
        canvas.drawText(String.valueOf(this.bestScore), this.kx * SCORE_X, this.ky * 60.0f, this.txt);
    }

    /** The ball that opens its eyes: selected (activated) ball first, then the hovered ball. */
    private final int activeBallCell() {
        if (this.engine.getHasSelection()) {
            int sr = this.engine.getSelRow();
            int sc = this.engine.getSelCol();
            if (sr >= 0 && sr < 9 && sc >= 0 && sc < 9 && this.engine.getBoard()[sr][sc] != 0) {
                return (sr * 9) + sc;
            }
        }
        int r = this.hoverR;
        int c = this.hoverC;
        if (r >= 0 && r < 9 && c >= 0 && c < 9 && this.engine.getBoard()[r][c] != 0) {
            return (r * 9) + c;
        }
        return -1;
    }

    private final void drawBalls(Canvas canvas, long now) {
        float scale;
        float alpha;
        MoveAnim moving = this.moveAnim;
        int active = this.eyeActive ? activeBallCell() : -1;
        float bob = -3.0f * Math.abs((float) Math.sin(((double) now) / 190.0d));
        int r = 0;
        while (r < 9) {
            int c = 0;
            while (c < 9) {
                int v = this.engine.getBoard()[r][c];
                if (v != 0) {
                    int cell = (r * 9) + c;
                    if (moving == null || cell != moving.getDestCell() || now - moving.getStart() >= moving.getDur()) {
                        boolean awake = cell == active;
                        float cy = cellCy(r) + (awake ? bob : 0.0f);
                        Long born = this.spawnAt.get(Integer.valueOf(cell));
                        if (born != null) {
                            float t = ((float) (now - born.longValue())) / 240.0f;
                            if (t < 1.0f) {
                                float scale2 = (0.28f * t) + 0.72f;
                                float alpha2 = Math.min(1.0f, 1.6f * t);
                                scale = scale2;
                                alpha = alpha2;
                                drawBall(canvas, cellCx(c), cy, v, awake, scale, alpha);
                            } else {
                                this.spawnAt.remove(Integer.valueOf(cell));
                            }
                        }
                        scale = 1.0f;
                        alpha = 1.0f;
                        drawBall(canvas, cellCx(c), cy, v, awake, scale, alpha);
                    }
                }
                c++;
            }
            r++;
        }
    }

    private final void drawBall(Canvas canvas, float cx, float cy, int colorIdx, boolean awake, float scale, float alpha) {
        if (alpha <= 0.02f) {
            return;
        }
        int idx = RangesKt.coerceIn(colorIdx, 1, 8);
        int a = (int) (((float) KotlinVersion.MAX_COMPONENT_VALUE) * alpha);
        float rd = scale * 16.5f;
        if (idx == 8) {
            sprite(canvas, R.drawable.ui_glow, cx - rd, cy - (rd * 0.63f), cx + rd, cy + (0.63f * rd), a);
        }
        Bitmap body = this.bodies[idx];
        this.dst.set((cx - rd) * this.kx, (cy - rd) * this.ky, (cx + rd) * this.kx, (cy + rd) * this.ky);
        if (body != null && !body.isRecycled()) {
            this.bmp.setAlpha(a);
            canvas.drawBitmap(body, (Rect) null, this.dst, this.bmp);
            this.bmp.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
        } else {
            this.fill.setColor(-1);
            this.fill.setAlpha(a);
            canvas.drawOval(this.dst, this.fill);
            this.fill.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
        }
        if (awake) {
            drawAwakeFace(canvas, cx, cy, rd, rd, a);
        } else {
            drawSleepFace(canvas, cx, cy, rd * 2.0f, a);
        }
    }

    private final void drawSleepFace(Canvas canvas, float cx, float cy, float d, int a) {
        float w = 0.27f * d;
        float h = w / aspectOf(R.drawable.ui_crescent);
        float ey = cy - (0.13f * d);
        int[] iArr = {-1, 1};
        for (int i = 0; i < 2; i++) {
            int sign = iArr[i];
            float ex = cx + (sign * d * 0.245f);
            sprite(canvas, R.drawable.ui_crescent, ex - (w / 2.0f), ey - (h / 2.0f), ex + (w / 2.0f), ey + (h / 2.0f), a);
        }
    }

    private final void drawAwakeFace(Canvas canvas, float cx, float cy, float ax, float ay, int a) {
        float eyeW = ax * 0.6f;
        float eyeH = ay * 0.52f;
        float off = ax * 0.4f;
        float eyeY = cy - (0.22f * ay);
        this.fill.setAlpha(a);
        this.fill.setColor(-1);
        int[] iArr = {-1, 1};
        for (int i = 0; i < 2; i++) {
            float ex = cx + (iArr[i] * off);
            this.dst.set((ex - (eyeW / 2.0f)) * this.kx, (eyeY - (eyeH / 2.0f)) * this.ky, ((eyeW / 2.0f) + ex) * this.kx, ((eyeH / 2.0f) + eyeY) * this.ky);
            canvas.drawOval(this.dst, this.fill);
        }
        this.fill.setAlpha(KotlinVersion.MAX_COMPONENT_VALUE);
        float pup = ay * 0.19f;
        float maxX = Math.max(0.0f, (eyeW * 0.5f) - (pup * 0.75f));
        float maxY = Math.max(0.0f, (eyeH * 0.5f) - (pup * 0.75f));
        int[] iArr2 = {-1, 1};
        for (int i2 = 0; i2 < 2; i2++) {
            int sign = iArr2[i2];
            float ex2 = (cx + (sign * off)) - ((sign * eyeW) * 0.06f);
            float ey2 = (eyeH * 0.06f) + eyeY;
            float px = ex2;
            float py = ey2;
            if (this.pointerActive) {
                float dx = this.pointerX - ex2;
                float dy = this.pointerY - ey2;
                float dist = (float) Math.sqrt((double) ((dx * dx) + (dy * dy)));
                if (dist > 0.001f) {
                    float atten = Math.min(1.0f, dist / (ay * 2.5f));
                    px += (dx / dist) * maxX * atten;
                    py += (dy / dist) * maxY * atten;
                }
            }
            sprite(canvas, R.drawable.ui_pupil, px - pup, py - pup, px + pup, py + pup, a);
        }
        float mw = ax * 0.42f;
        float mh = mw / aspectOf(R.drawable.ui_crescent);
        sprite(canvas, R.drawable.ui_crescent, cx - (mw / 2.0f), cy + (ay * 0.16f), cx + (mw / 2.0f), cy + (0.16f * ay) + mh, a);
    }

    private final void drawMoveGhost(Canvas canvas, long now) {
        MoveAnim a = this.moveAnim;
        if (a == null) {
            return;
        }
        float t = RangesKt.coerceIn(((float) (now - a.getStart())) / ((float) a.getDur()), 0.0f, 1.0f);
        int segs = a.getPath().size() - 1;
        float pos = t * segs;
        int i = Math.min(Math.max(0, segs - 1), (int) pos);
        float f = pos - i;
        int c1 = a.getPath().get(i).intValue();
        int c2 = a.getPath().get(Math.min(segs, i + 1)).intValue();
        float x = cellCx(c1 % 9) + ((cellCx(c2 % 9) - cellCx(c1 % 9)) * f);
        float y = cellCy(c1 / 9) + ((cellCy(c2 / 9) - cellCy(c1 / 9)) * f);
        drawBall(canvas, x, y, a.getColor(), false, 1.0f, 1.0f);
        if (t >= 1.0f) {
            this.moveAnim = null;
        }
    }

    private final void drawBooms(Canvas canvas, long now) {
        BoomAnim a = this.boomAnim;
        if (a == null) {
            return;
        }
        float t = RangesKt.coerceIn(((float) (now - a.getStart())) / ((float) a.getDur()), 0.0f, 1.0f);
        int length = a.getCells().length;
        for (int i = 0; i < length; i++) {
            int v = a.getColors()[i];
            if (v != 0) {
                int cell = a.getCells()[i];
                drawBall(canvas, cellCx(cell % 9), cellCy(cell / 9), v, false, (0.55f * t) + 1.0f, 1.0f - t);
            }
        }
        if (t >= 1.0f) {
            this.boomAnim = null;
        }
    }

    private final void drawPanel(Canvas canvas) {
        sprite$default(this, canvas, R.drawable.ui_score, SCORE_L, SCORE_T, 532.7f, 95.4f, 0, 64, null);
        this.txt.setTypeface(this.tfHei);
        this.txt.setColor(TEXT_GOLD);
        this.txt.setTextAlign(Paint.Align.LEFT);
        this.txt.setTextSize(this.ky * 28.0f);
        canvas.drawText(String.valueOf(this.engine.getScore()), this.kx * NUM_L, this.ky * NUM_BASE, this.txt);
        this.fill.setColor(-15856114);
        canvas.drawRect(this.kx * PRV_L, this.ky * PRV_T, this.kx * 567.9f, this.ky * 180.2f, this.fill);
        for (int i = 0; i < 3; i++) {
            float cx = ((i + ROW_TXT_DY) * 40.0f) + PRV_L;
            drawBall(canvas, cx, 160.2f, this.engine.getPreview()[i], false, 1.0f, 1.0f);
        }
        drawSwitchRow(canvas, ROW1_T, R.drawable.ui_chk_eyes, this.eyeActive, this.hitRow1);
        drawSwitchRow(canvas, ROW2_T, R.drawable.ui_chk_path, this.showPath, this.hitRow2);
        spriteTL$default(this, canvas, R.drawable.ui_speaker, SND_L, SND_T, ROW_H, 0, 32, null);
        if (!this.muted) {
            spriteTL$default(this, canvas, R.drawable.ui_waves, 468.1f, 236.2f, 12.0f, 0, 32, null);
        }
        sprite$default(this, canvas, R.drawable.ui_track, TRACK_L, TRACK_T, 571.2f, 245.20001f, 0, 64, null);
        float frac = this.muted ? 0.0f : 1.0f;
        float knobX = (82.0f * frac) + TRACK_L;
        sprite$default(this, canvas, R.drawable.ui_knob, knobX, KNOB_Y, knobX + KNOB_W, 251.6f, 0, 64, null);
        this.hitVol.set(477.2f, 227.6f, 575.2f, 253.6f);
        sprite$default(this, canvas, R.drawable.ui_lbl_difficulty, DIFF_LBL_L, DIFF_LBL_T, 503.80002f, 271.9f, 0, 64, null);
        this.txt.setTypeface(this.tfHei);
        this.txt.setColor(TEXT_DARK);
        this.txt.setTextAlign(Paint.Align.CENTER);
        this.txt.setTextSize(this.ky * 20.0f);
        canvas.drawText(diffName(), this.kx * DIFF_CX, this.ky * DIFF_BASE, this.txt);
        this.hitBtn1.set(446.3f, 309.8f, 565.3f, 339.8f);
        sprite$default(this, canvas, R.drawable.ui_btn_heroes, BTN_L, BTN1_T, BTN_R, BTN1_B, 0, 64, null);
        this.hitBtn2.set(446.3f, 347.6f, 565.3f, 381.6f);
        sprite$default(this, canvas, R.drawable.ui_btn_help, BTN_L, BTN2_T, BTN_R, BTN2_B, 0, 64, null);
        this.hitBtn3.set(446.3f, 387.3f, 565.3f, 421.3f);
        if (this.engine.getGameOver()) {
            sprite$default(this, canvas, R.drawable.ui_btn_start, BTN_L, BTN3_T, BTN_R, BTN3_B, 0, 64, null);
        } else {
            sprite$default(this, canvas, R.drawable.ui_btn_exit, BTN_L, BTN3_T, BTN_R, BTN3_B, 0, 64, null);
        }
    }

    private final void drawSwitchRow(Canvas canvas, float y, int labelId, boolean on, RectF out) {
        sprite$default(this, canvas, R.drawable.ui_row_plate, ROW_L, y, 569.9f, y + ROW_H, 0, 64, null);
        if (on) {
            sprite$default(this, canvas, R.drawable.ui_tick, 456.4f, y + ROW_CHK_DY, 469.9f, ROW_CHK_DY + y + ROW_CHK, 0, 64, null);
        }
        spriteTL$default(this, canvas, labelId, 469.9f, y + ROW_TXT_DY, 10.5f, 0, 32, null);
        out.set(450.9f, y - 3.0f, 573.9f, y + ROW_H + 3.0f);
    }

    private final String diffName() {
        switch (this.engine.getDifficulty()) {
            case 10:
                return "easy";
            case 30:
                return "difficult";
            default:
                return "normal";
        }
    }

    private final void drawWindowButtons(Canvas canvas) {
        this.hitWinX.set(608.0f, 0.0f, 639.0f, 27.0f);
        sprite$default(this, canvas, R.drawable.ui_win_plate, 588.6f, 1.0f, 609.4f, 21.8f, 0, 64, null);
        sprite$default(this, canvas, R.drawable.ui_win_bar, 594.5f, 7.0f, 603.5f, 16.0f, 0, 64, null);
        sprite$default(this, canvas, R.drawable.ui_win_plate, 612.5f, 1.0f, 633.3f, 21.8f, 0, 64, null);
        sprite$default(this, canvas, R.drawable.ui_win_x, 618.5f, 7.0f, 627.5f, 16.0f, 0, 64, null);
    }

    private final void drawDialog(Canvas canvas) {
        this.fill.setShader(null);
        this.fill.setColor(1140850688);
        canvas.drawRect(0.0f, 0.0f, this.vw, this.vh, this.fill);
        this.txt.setColor(TEXT_DARK);
        switch (this.dialog) {
            case 1:
                sprite$default(this, canvas, R.drawable.ui_dlg_panel, DLG1_L, DLG1_T, 380.5f, 340.5f, 0, 64, null);
                sprite$default(this, canvas, R.drawable.ui_dlg_title, 171.3f, 160.5f, 304.7f, 192.4f, 0, 64, null);
                sprite$default(this, canvas, R.drawable.ui_dlg_line, 100.1f, 194.0f, 380.1f, 195.0f, 0, 64, null);
                this.txt.setTypeface(this.tfKai);
                this.txt.setColor(TEXT_DARK);
                this.txt.setTextAlign(Paint.Align.CENTER);
                this.txt.setTextSize(this.ky * 19.0f);
                canvas.drawText("请选择难度！", this.kx * 240.0f, this.ky * 265.5f, this.txt);
                String[] names = {"容易", "一般", "困难"};
                int[] values = {10, 20, 30};
                float[] xs = {17.4f, 108.5f, 200.6f};
                int i = 0;
                for (int i2 = 3; i < i2; i2 = 3) {
                    float x = xs[i] + DLG1_L;
                    this.radioRects[i].set(x - 3.0f, 309.7f - 4.0f, x + 53.0f, 309.7f + 18.0f);
                    int i3 = i;
                    sprite$default(this, canvas, R.drawable.ui_checkbox, x, 309.7f + 1.0f, x + 16.0f, 309.7f + 17.0f, 0, 64, null);
                    if (this.engine.getDifficulty() == values[i3]) {
                        sprite$default(this, canvas, R.drawable.ui_tick, x + 1.0f, 309.7f + 2.0f, x + 15.0f, 309.7f + 16.0f, 0, 64, null);
                    }
                    this.txt.setTypeface(this.tfKai);
                    this.txt.setColor(TEXT_DARK);
                    this.txt.setTextAlign(Paint.Align.LEFT);
                    this.txt.setTextSize(this.ky * 11.0f);
                    canvas.drawText(names[i3], (x + 20.0f) * this.kx, (309.7f + 14.0f) * this.ky, this.txt);
                    i = i3 + 1;
                }
                this.txt.setTextAlign(Paint.Align.CENTER);
                break;
            case 2:
                this.txt.setTypeface(this.tfKai);
                this.txt.setColor(TEXT_DARK);
                this.txt.setTextAlign(Paint.Align.CENTER);
                this.txt.setTextSize(this.ky * 26.0f);
                canvas.drawText("游戏说明", this.kx * 240.0f, this.ky * 118.0f, this.txt);
                this.txt.setTextSize(this.ky * ROW_CHK);
                this.txt.setTextAlign(Paint.Align.LEFT);
                List<String> lines = Arrays.asList("· 鼠标点一颗球选中它，再点空格把它移过去", "· 球只能沿上下左右的空格走，不能穿过别的球", "· 同色（白色魔法球可当任意色）连成 5 颗就消除", "· 5 颗 10 分，每多 1 颗多 5 分", "· 没消掉会补 3 颗新球，颜色提前告诉你", "· 棋盘放不下新球就结束了", "· 难度只影响白色魔法球出现的频率", "· 点「结束游戏」直接开新局");
                float ly = 158.0f;
                for (String l : lines) {
                    canvas.drawText(l, this.kx * 80.0f, this.ky * ly, this.txt);
                    ly += 23.0f;
                }
                this.txt.setTextAlign(Paint.Align.CENTER);
                this.txt.setTextSize(this.ky * 12.0f);
                canvas.drawText("点任意位置关闭", this.kx * 240.0f, this.ky * 396.0f, this.txt);
                break;
            case 3:
                sprite$default(this, canvas, R.drawable.ui_panel, 59.5f, 59.5f, 420.5f, 420.5f, 0, 64, null);
                sprite$default(this, canvas, R.drawable.ui_list_bg, 60.0f, 60.0f, 421.0f, 319.5f, 0, 64, null);
                this.txt.setTypeface(this.tfSong);
                this.txt.setColor(TEXT_DARK);
                this.txt.setTextAlign(Paint.Align.CENTER);
                this.txt.setTextSize(this.ky * 20.0f);
                canvas.drawText("当前世界十大高手", this.kx * 240.0f, this.ky * 88.0f, this.txt);
                this.txt.setTypeface(this.tfSong);
                this.txt.setTextSize(this.ky * 13.0f);
                for (int i4 = 0; i4 < 10; i4++) {
                    float y = (i4 * 23.6f) + 138.0f;
                    this.txt.setTextAlign(Paint.Align.LEFT);
                    canvas.drawText("No." + (i4 + 1), this.kx * 96.0f, (y + 10.0f) * this.ky, this.txt);
                    if (i4 == 0) {
                        canvas.drawText(this.heroName, this.kx * 162.0f, (y + 10.0f) * this.ky, this.txt);
                        this.txt.setTextAlign(Paint.Align.RIGHT);
                        canvas.drawText(String.valueOf(this.bestScore), this.kx * 396.0f, (10.0f + y) * this.ky, this.txt);
                    } else {
                        this.txt.setTextAlign(Paint.Align.LEFT);
                        canvas.drawText("—", this.kx * 162.0f, (10.0f + y) * this.ky, this.txt);
                    }
                }
                this.txt.setTextAlign(Paint.Align.CENTER);
                this.txt.setTextSize(this.ky * 11.0f);
                canvas.drawText("点任意位置关闭", this.kx * 240.0f, this.ky * 400.0f, this.txt);
                break;
        }
        this.txt.setTextAlign(Paint.Align.LEFT);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        switch (event.getActionMasked()) {
            case 0:
                this.downX = event.getX();
                this.downY = event.getY();
                this.dragged = false;
                updateHover(event.getX(), event.getY());
                break;
            case 1:
                if (!this.dragged) {
                    onClick(event.getX() / this.kx, event.getY() / this.ky);
                    break;
                }
                break;
            case 2:
                if (Math.abs(event.getX() - this.downX) > 14.0f || Math.abs(event.getY() - this.downY) > 14.0f) {
                    this.dragged = true;
                }
                updateHover(event.getX(), event.getY());
                break;
            case 3:
                this.dragged = true;
                this.pointerActive = false;
                this.hoverR = -1;
                this.hoverC = -1;
                break;
        }
        invalidate();
        return true;
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getActionMasked();
        if (action == 7 || action == 9) {
            updateHover(event.getX(), event.getY());
            invalidate();
            return true;
        }
        if (action == 10) {
            this.pointerActive = false;
            this.hoverR = -1;
            this.hoverC = -1;
            invalidate();
            return true;
        }
        return super.onGenericMotionEvent(event);
    }

    private final void updateHover(float sxp, float syp) {
        float x = sxp / this.kx;
        float y = syp / this.ky;
        this.pointerX = x;
        this.pointerY = y;
        this.pointerActive = true;
        if (x >= 60.0f && x < 420.0f && y >= 60.0f && y < 420.0f) {
            this.hoverC = RangesKt.coerceIn((int) ((x - 60.0f) / 40.0f), 0, 8);
            this.hoverR = RangesKt.coerceIn((int) ((y - 60.0f) / 40.0f), 0, 8);
            return;
        }
        this.hoverR = -1;
        this.hoverC = -1;
    }

    private final void onClick(float x, float y) {
        if (this.hitWinX.contains(x, y)) {
            play(this.sBtn, 0.6f);
            ((Activity) getContext()).finish();
            return;
        }
        if (this.dialog == 2 || this.dialog == 3) {
            this.dialog = 0;
            play(this.sBtn, ROW_TXT_DY);
        } else if (this.dialog == 1) {
            int length = this.radioRects.length;
            for (int i = 0; i < length; i++) {
                if (this.radioRects[i].contains(x, y)) {
                    this.engine.setDifficulty(new int[]{10, 20, 30}[i]);
                    play(this.sBtn, 0.7f);
                    this.dialog = 0;
                    this.engine.newGame();
                    this.nextStepAt = SystemClock.uptimeMillis() + 200;
                    return;
                }
            }
        } else if (this.hitRow1.contains(x, y)) {
            this.eyeActive = !this.eyeActive;
            play(this.sBtn, ROW_TXT_DY);
        } else if (this.hitRow2.contains(x, y)) {
            this.showPath = !this.showPath;
            play(this.sBtn, ROW_TXT_DY);
        } else if (this.hitVol.contains(x, y)) {
            this.muted = !this.muted;
            play(this.sBtn, 0.4f);
        } else if (this.hitBtn1.contains(x, y)) {
            this.dialog = 3;
            play(this.sBtn, ROW_TXT_DY);
        } else if (this.hitBtn2.contains(x, y)) {
            this.dialog = 2;
            play(this.sBtn, ROW_TXT_DY);
        } else if (this.hitBtn3.contains(x, y)) {
            play(this.sBtn, 0.6f);
            if (this.engine.getGameOver()) {
                this.engine.newGame();
                this.nextStepAt = SystemClock.uptimeMillis() + 200;
                return;
            }
            this.dialog = 1;
        } else if (x >= 60.0f && x < 420.0f && y >= 60.0f && y < 420.0f) {
            int c = RangesKt.coerceIn((int) ((x - 60.0f) / 40.0f), 0, 8);
            int r = RangesKt.coerceIn((int) ((y - 60.0f) / 40.0f), 0, 8);
            if (this.engine.getGameOver() || this.engine.getBusy()) {
                return;
            }
            if (this.engine.getBoard()[r][c] != 0) {
                if (this.engine.select(r, c)) {
                    play(this.acIds[0], 0.55f);
                }
            } else if (this.engine.getHasSelection() && !this.engine.requestMove(r, c)) {
                play(this.sSorry, 0.8f);
            }
        }
    }

    public final boolean handleKey(int keyCode, KeyEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return false;
    }

    private final int blend(int base, int other, float t) {
        float f = 1;
        int r = (int) ((Color.red(base) * (f - t)) + (Color.red(other) * t));
        int g = (int) ((Color.green(base) * (f - t)) + (Color.green(other) * t));
        int b = (int) ((Color.blue(base) * (f - t)) + (Color.blue(other) * t));
        return Color.rgb(r, g, b);
    }
}

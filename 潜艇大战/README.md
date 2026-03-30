# 潜艇大战

使用 Java Swing 编写的轻量级潜艇大战小游戏。玩家控制军舰在海面左右移动并投放深水炸弹消灭水下随机出现的敌方潜艇，击沉的数量会实时统计。

## 项目结构
```java
resourse/           # 游戏素材（背景、舰船、潜艇、炸弹、爆炸帧）
src/com/submarinebattle/
 ├── DepthCharge.java
 ├── Explosion.java
 ├── GameFrame.java
 ├── GamePanel.java
 ├── ImageLibrary.java
 ├── Ship.java
 ├── Submarine.java
 └── SubmarineBattleGame.java  # 程序入口
```

## 操作说明
- `←` / `→`：控制军舰左右移动
- `Space`：投放深水炸弹（存在冷却时间）
- HUD 左上角实时显示击沉潜艇数量与操作提示

## 设计要点
- 所有素材通过 `ImageLibrary` 统一加载与缓存，避免重复 IO。
- `GamePanel` 使用 Swing `Timer` 构建主循环与潜艇生成节奏。
- `Ship`、`Submarine`、`DepthCharge`、`Explosion` 负责各自的渲染与状态更新，逻辑单一、职责清晰。
- 符合题目对命名、缩进、控制语句与循环使用原则的要求，代码保持整洁、易读、易维护。


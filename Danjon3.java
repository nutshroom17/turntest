import java.io.*;
import java.util.Random;
import java.util.ArrayList;
import java.util.Collections;
class Skill {
 String name;
 int power;
 int shield;
 int weight;
 String detail;
 String announce;
 boolean tame;
 Skill(String name, int power, int shield, int weight, boolean tame, String announce, String detail) {
  this.name = name;
  this.power = power;
  this.shield = shield;
  this.weight = weight;
  this.tame = tame;
  this.announce = announce;
  this.detail = detail;
 }
}
class Enemy {
 String name;
 int hp;
 int power;
 String detail;
 Enemy(String name, int hp, int power, String detail) {
  this.name = name;
  this.hp = hp;
  this.power = power;
  this.detail = detail;
 }
}
public class Danjon3 {
 static int Hero = 10;
 static int Round = 0;
 static int Shield = 0;
 static int Potion = 0;
 //共有資源
 public static void main(String[] args) throws InterruptedException {
  ArrayList<Skill> skills = new ArrayList<>();
  skills.add(new Skill("斬撃" , 2, 0, 30, false,
     "あなたは剣を振った。",
     "2ダメージを与える。"));
  skills.add(new Skill("ガード" , 0, 2, 30, false,
     "あなたは盾を構えた。",
     "2シールドをもらう。"));
  skills.add(new Skill("盾突き" , 1, 1, 30, false,
     "あなたは盾で攻撃した。",
     "1ダメージを与え、1シールドをもらう。"));
  skills.add(new Skill("全力攻撃" , 9999, 0, 5, false,
     "体が勝手に動いた。凄まじい攻撃を出した。",
     "もう勝った。"));
  //スキルデッキ
  Thread.sleep(1000);
  System.out.println("良い日和だ。");
  Thread.sleep(1000);
  System.out.println("あなたは勇者。森の中を散策している。");
  Thread.sleep(2000);
  System.out.println("あっちの草むらはなんか変だ。");
  Thread.sleep(1500);
  System.out.println("ガサガサ...");
  Enemy alien = new Enemy("宇宙人", 10, 1,
     "別にタ〇ピーではない。通常攻撃はざこだが、3ターンごとに強力な攻撃を使う。");
  Thread.sleep(1000);
  System.out.println(" _ _______ _");
  System.out.println(" _dMMMb._ .adOOOOOOOOOba. _,dMMMb_");
  System.out.println(" dP' ~YMMb dOOOOOOOOOOOOOOOb aMMP~ `Yb");
  System.out.println(" V ~^Mb dOOOOOOOOOOOOOOOOOb dM^~ V");
  System.out.println(" `Mb. dOOOOOOOOOOOOOOOOOOOb ,dM'");
  System.out.println(" `YMb._ |OOOOOOOOOOOOOOOOOOOOO| _,dMP'");
  System.out.println(" __ `YMMM| OP'~^YOOOOOOOOOOOP^~`YO |MMMP' __");
  System.out.println(" ,dMMMb. ~~' OO `YOOOOOP' OO `~~ ,dMMMb.");
  System.out.println(" _,dP~ `YMba_ OOb `OOO' dOO _aMMP' ~Yb._");
  System.out.println(" &lt;MMP' `~YMMa_ YOOo @ OOO @ oOOP _adMP~' `YMM&gt;");
  System.out.println(" `YMMMM|`OOOo OOO oOOO'/MMMMP'");
  System.out.println(" ,aa. `~YMMb `OOOb._,dOOOb._,dOOO'dMMP~' ,aa.");
  System.out.println(" ,dMYYMba._ `OOOOOOOOOOOOOOOOO' _,adMYYMb.");
  System.out.println(" ,MP' `YMMba._ OOOOOOOOOOOOOOOOO _,adMMP' `YM.");
  System.out.println(" MP' ~YMMMba._ YOOOOPVVVVVYOOOOP _,adMMMMP~ `YM");
  System.out.println(" YMb ~YMMMM|`OOOOI`````IOOOOO'/MMMMP~ dMP");
  System.out.println(" `Mb. `YMMMb`OOOI,,,,,IOOOO'dMMMP' ,dM'");
  System.out.println(" `' `OObNNNNNdOO' `'");
  System.out.println(" `~OOOOO~'");
  Thread.sleep(1000);
  System.out.println(alien.name + "が現れた。");
  Thread.sleep(1000);
  System.out.println(alien.detail);
  Thread.sleep(2000);
  System.out.println("3ターン後を、気をつけなさい。");
  Thread.sleep(2000);
  //モンスター生成
  System.out.println("ルール：３つのスロットをスキルカードでランダムに埋める。行動番号を入力しカードを使って、敵を倒そう。");
  Thread.sleep(2500);
  while (Hero > 0 && alien.hp > 0) {
   Round ++;
   //ターンを回す
   Refresh(skills);
   //スキルを並び替える
   System.out.println(" ");
   System.out.println("Round" + Round);
   Thread.sleep(1000);
   System.out.println("次の行動を選びなさい。");
   Thread.sleep(1000);
   System.out.println("あなたのHP: " + Hero);
   System.out.println("モンスターHP: " + alien.hp);
   Thread.sleep(1000);
   System.out.println("");
   System.out.println("1 シールドは 1 ダメージだけを吸収できる。ターン終了後、シールドは自動的に消える。");
   Thread.sleep(1000);
   System.out.println("");
   Skill slot1 = randSkill(skills);
   Skill slot2 = randSkill(skills);
   Skill slot3 = randSkill(skills);
   System.out.println("1 " + slot1.name + "：" + slot1.detail);
   System.out.println("2 " + slot2.name + "：" + slot2.detail);
   System.out.println("3 " + slot3.name + "：" + slot3.detail);
    //ターン行動
   BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
   try {
    String line = reader.readLine();
    int i = Integer.parseInt(line);
    //自分の行動
    if(i == 1) {
     Skill selectedSkill = slot1;
     alien.hp -= selectedSkill.power;
     Shield += selectedSkill.shield;
     Thread.sleep(500);
     System.out.println(selectedSkill.announce);
     Thread.sleep(1000);
     if (selectedSkill.power > 0) {
     System.out.println(" _____");
     System.out.println(" \\ /");
     System.out.println(" | |");
     System.out.println(".__. | |_____________________________________________");
     System.out.println("| |_________| | \\");
     System.out.println("| | | |________________________________________________\\");
     System.out.println("| |_________| | /");
     System.out.println("|__| | |_____________________________________________ /");
     System.out.println(" | |");
     System.out.println(" | |");
     System.out.println(" /___\\");
      System.out.println(selectedSkill.power + "ダメージを与えた。");
     } else {
      System.out.print("");
     }
     if (selectedSkill.shield > 0) {
      Thread.sleep(1000);
System.out.println(" ____________________ ");
System.out.println("|<><><> | | <><><>|");
System.out.println("|<> | | <>|");
System.out.println("|<> | | <>|");
System.out.println("|<> .--------. <>|");
System.out.println("| | () | |");
System.out.println("|_____| (O\\/O) |_____|");
System.out.println("| \\ /\\ / |");
System.out.println("|------\\ \\/ /------|");
System.out.println("| '.__.' |");
System.out.println("| | | |");
System.out.println(": | | :");
System.out.println(" \\<> | | <>/ ");
System.out.println(" \\<> | | <>/ ");
System.out.println(" \\<> | | <>/ ");
System.out.println(" `\\<> | | <>/' ");
System.out.println(" `-.| |.-` ");
System.out.println(" '--' ");
      System.out.println(selectedSkill.shield + "シールドを得た。");
     } else {
      System.out.print("");
     }
    } else if(i == 2) {
     Skill selectedSkill = slot2;
     alien.hp -= selectedSkill.power;
     Shield += selectedSkill.shield;
     Thread.sleep(500);
     System.out.println(selectedSkill.announce);
     Thread.sleep(1000);
     if (selectedSkill.power > 0) {
     System.out.println(" _____");
     System.out.println(" \\ /");
     System.out.println(" | |");
     System.out.println(".__. | |_____________________________________________");
     System.out.println("| |_________| | \\");
     System.out.println("| | | |________________________________________________\\");
     System.out.println("| |_________| | /");
     System.out.println("|__| | |_____________________________________________ /");
     System.out.println(" | |");
     System.out.println(" | |");
     System.out.println(" /___\\");
      System.out.println(selectedSkill.power + "ダメージを与えた。");
     } else {
      System.out.print("");
     }
     if (selectedSkill.shield > 0) {
      Thread.sleep(1000);
System.out.println(" ____________________ ");
System.out.println("|<><><> | | <><><>|");
System.out.println("|<> | | <>|");
System.out.println("|<> | | <>|");
System.out.println("|<> .--------. <>|");
System.out.println("| | () | |");
System.out.println("|_____| (O\\/O) |_____|");
System.out.println("| \\ /\\ / |");
System.out.println("|------\\ \\/ /------|");
System.out.println("| '.__.' |");
System.out.println("| | | |");
System.out.println(": | | :");
System.out.println(" \\<> | | <>/ ");
System.out.println(" \\<> | | <>/ ");
System.out.println(" \\<> | | <>/ ");
System.out.println(" `\\<> | | <>/' ");
System.out.println(" `-.| |.-` ");
System.out.println(" '--' ");
      System.out.println(selectedSkill.shield + "シールドを得た。");
     } else {
      System.out.print("");
     }
    } else if(i == 3) {
     Skill selectedSkill = slot3;
     alien.hp -= selectedSkill.power;
     Shield += selectedSkill.shield;
     Thread.sleep(500);
     System.out.println(selectedSkill.announce);
     Thread.sleep(1000);
     if (selectedSkill.power > 0) {
     System.out.println(" _____");
     System.out.println(" \\ /");
     System.out.println(" | |");
     System.out.println(".__. | |_____________________________________________");
     System.out.println("| |_________| | \\");
     System.out.println("| | | |________________________________________________\\");
     System.out.println("| |_________| | /");
     System.out.println("|__| | |_____________________________________________ /");
     System.out.println(" | |");
     System.out.println(" | |");
     System.out.println(" /___\\");
      System.out.println(selectedSkill.power + "ダメージを与えた。");
     } else {
      System.out.print("");
     }
     if (selectedSkill.shield > 0) {
      Thread.sleep(1000);
System.out.println(" ____________________ ");
System.out.println("|<><><> | | <><><>|");
System.out.println("|<> | | <>|");
System.out.println("|<> | | <>|");
System.out.println("|<> .--------. <>|");
System.out.println("| | () | |");
System.out.println("|_____| (O\\/O) |_____|");
System.out.println("| \\ /\\ / |");
System.out.println("|------\\ \\/ /------|");
System.out.println("| '.__.' |");
System.out.println("| | | |");
System.out.println(": | | :");
System.out.println(" \\<> | | <>/ ");
System.out.println(" \\<> | | <>/ ");
System.out.println(" \\<> | | <>/ ");
System.out.println(" `\\<> | | <>/' ");
System.out.println(" `-.| |.-` ");
System.out.println(" '--' ");
      System.out.println(selectedSkill.shield + "シールドを得た。");
     } else {
      System.out.print("");
     }
     //
    } else if(i == 666) {
     Hero -= 9999;
     Thread.sleep(500);
     System.out.println("悪魔の数字だ。");
    } else if(i == 777) {
     Hero = 9999;
     Thread.sleep(500);
     System.out.println("パチン神の加護をもらった。今のHPは" + Hero);
    } else {
     Thread.sleep(500);
     System.out.println("注意力が散漫になった。");
    }
    if(alien.hp <= 0) {
     Thread.sleep(1000);
     System.out.println("敵を倒した。");
    } else {
    //敵の死亡判定
     //敵の攻撃力
     if(Round % 3 == 0) {
      alien.power += 3;
      Thread.sleep(1000);
      System.out.println("モンスターが強力な攻撃を仕掛けてきた！痛いかも。");
     } else {
      Thread.sleep(1000);
      System.out.println("モンスターが攻撃を仕掛けてきた。");
     }
     //敵の攻撃
     if(Shield > alien.power) {
      Thread.sleep(1000);
      System.out.println((Shield - alien.power) + "シールドを失った。");
     } else if(Shield > 0) {
      Hero = Hero - (alien.power - Shield);
      Thread.sleep(1000);
      System.out.println((alien.power - Shield) + "ダメージを受けた。");
      Thread.sleep(1650);
      System.out.println(Shield + "シールドを失った。");
      alien.power = 1;
     } else {
      Hero -= alien.power;
      Thread.sleep(1000);
      System.out.println(alien.power + "ダメージを受けた。");
      Thread.sleep(650);
      alien.power = 1;
     }
    }
   //シールドを復元
   Shield = 0;
   } catch (IOException e) {
    System.out.println(e);
   }catch (NumberFormatException e) {
    System.out.println("数字を入力してください。");
   }
   //ゲーム終了の判定
   if(Hero > 0 && alien.hp > 0) {
    Thread.sleep(1000);
    System.out.println("次の攻撃がきそうだ。");
   } else if(Hero <= 0) {
    Thread.sleep(650);
    System.out.println("You died");
   } else {
    Thread.sleep(650);
    System.out.println("You win");
   }
  }
  if(Hero <= 0) {
   Thread.sleep(1000);
   System.out.println("“悔しい...”");
   Thread.sleep(1000);
   System.out.println("“こんなタコみたいなやつに...”");
   Thread.sleep(650);
   System.out.println(" |");
   System.out.println(" \\ /");
   System.out.println(" .---.");
   System.out.println(" '-. | | .-'");
   System.out.println(" ___| |___");
   System.out.println(" -= [ ] =-");
   System.out.println(" `---. .---'");
   System.out.println(" __||__ | | __||__");
   System.out.println(" '-..-' | | '-..-'");
   System.out.println(" || | | ||");
   System.out.println(" ||_.-| |-,_||");
   System.out.println(" .-\"` `\"`'` `\"-.");
   System.out.println(" .' '.");
   Thread.sleep(650);
   System.out.println("おやすみ。");
  } else {
   Round = 0;
   Hero = 10;
   System.out.println("HPは" + Hero + "になった。");
   Thread.sleep(2000);
   System.out.println(alien.name + "を倒した。");
   Thread.sleep(1000);
   System.out.println("森は平和を取り戻した。");
   Thread.sleep(1000);
   System.out.println("ん？何か落ちたそうだ。");
   skills.add(new Skill("タメ攻撃" , 5, 0, 20, true,
   "あなたは剣を強く振った。",
   "5ダメージを与える。"));
   skills.add(new Skill("真剣構え" , 0, 5, 20, true,
   "あなたは盾を真剣に構った。",
   "5シールドをもらう。"));
   Potion = 2;
   Thread.sleep(2000);
   System.out.println("");
   System.out.println("\"タメ攻撃\"を身につけた。");
   Thread.sleep(1000);
   System.out.println("タメ攻撃: 5ダメージを与える。");
   Thread.sleep(2000);
   System.out.println("");
   System.out.println("\"真剣構え\"を身につけた。");
   Thread.sleep(1000);
   System.out.println("真剣構え: 5シールドをもらう。");
   Thread.sleep(2000);
   System.out.println("");
   System.out.println("回復薬を２個もらった。");
   Thread.sleep(2000);
   System.out.println("");
   System.out.println("シールドは消えなくなった。");
   Thread.sleep(2000);
//-----------------------------------------------------------------------------
   System.out.println("");
   System.out.println("");
   Thread.sleep(1000);
System.out.println(" !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
System.out.println(" !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!` `4!!!!!!!!!!~4!!!!!!!!!!!!!!!!!");
System.out.println(" !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!! <~: ~!!!~ .. 4!!!!!!!!!!!!!!!");
System.out.println(" !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!! ~~~~~~~ ' ud$$$$$ !!!!!!!!!!!!!!!");
System.out.println(" !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!! ~~~~~~~~~: ?$$$$$$$$$ !!!!!!!!!!!!!!");
System.out.println(" !!!!!!!!!!!` ``~!!!!!!!!!!!!!! ~~~~~ \"*$$$$$k `!!!!!!!!!!!!!");
System.out.println(" !!!!!!!!!! $$$$$bu. '~!~` . '~~~~ :~~~~ `4!!!!!!!!!!!");
System.out.println(" !!!!!!!!! $$$$$$$$$$$c .zW$$$$$E ~~~~ ~~~~~~~~ ~~~~~: '!!!!!!!!!!");
System.out.println(" !!!!!!!!! d$$$$$$$$$$$$$$$$$$$$$$E ~~~~~ '~~~~~~~~ ~~~~~ !!!!!!!!!!");
System.out.println(" !!!!!!!!> 9$$$$$$$$$$$$$$$$$$$$$$$ '~~~~~~~ '~~~~~~~~ ~~~~ !!!!!!!!!!");
System.out.println(" !!!!!!!!> $$$$$$$$$$$$$$$$$$$$$$$$b ~~~ '~~~~~~~ '~~~ '!!!!!!!!!!");
System.out.println(" !!!!!!!!> $$$$$$$$$$$$$$$$$$$$$$$$$$$cuuue$$N. ~ ~~~ !!!!!!!!!!!");
System.out.println(" !!!!!!!!! **$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$Ne ~~~~~~~~ `!!!!!!!!!!!");
System.out.println(" !!!!!!!!! J$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$N ~~~~~ zL '!!!!!!!!!!");
System.out.println(" !!!!!!!! d$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$c z$$$c `!!!!!!!!!");
System.out.println(" !!!!!!!> <$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$> 4!!!!!!!!");
System.out.println(" !!!!!!! $$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$ !!!!!!!!");
System.out.println(" !!!!!!! <$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$*\" ....:!!");
System.out.println(" !!!!!!~ 9$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$e@$N '!!!!!!!");
System.out.println(" !!!!!! 9$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$ !!!!!!!");
System.out.println(" !!!!!! $$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$\"\"$$$$$$$$$$$~ ~~4!!!!");
System.out.println(" !!!!!! 9$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$ $$$$$$$Lue :::!!!!");
System.out.println(" !!!!!!> 9$$$$$$$$$$$$\" '$$$$$$$$$$$$$$$$$$$$$$$$$$$ $$$$$$$$$$ !!!!!!!");
System.out.println(" !!!!!!! '$$*$$$$$$$$E '$$$$$$$$$$$$$$$$$$$$$$$$$$$u.@$$$$$$$$$E '!!!!!!!");
System.out.println(" !!!!~` .eeW$$$$$$$$ :$$$$$$$$$$$$$***$$$$$$$$$$$$$$$$$$$$u. `~!!!!!");
System.out.println(" !!> .:!h '$$$$$$$$$$$$ed$$$$$$$$$$$$Fz$$b $$$$$$$$$$$$$$$$$$$$$F '!h. !!!");
System.out.println(" !!!!!!!!L '$**$$$$$$$$$$$$$$$$$$$$$$ *$$$ $$$$$$$$$$$$$$$$$$$$F !!!!!!!!!");
System.out.println(" !!!!!!!!! d$$$$$$$$$$$$$$$$$$$$$$$$buud$$$$$$$$$$$$$$$$$$$$\" !!!!!!!!!!");
System.out.println(" !!!!!!! .<! #$$*\"$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$* :!!!!!!!!!!!");
System.out.println(" !!!!!!!!!!!!: d$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$# :!!!!!!!!!!!!!");
System.out.println(" !!!!!!!!!!!~ : '#$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$$*\" !!!!!!!!!!!!!!!");
System.out.println(" !!!!!!!!!! !!!!!: ^\"**$$$$$$$$$$$$$$$$$$$$**#\" .:>!!!!!!!!!!!!!!!!!");
System.out.println(" !!!!!!!!!!!!!!!!!!!!!:... .::!!!!!!!!!!!!!!!!!!!!!!!!");
System.out.println(" !!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!");
   System.out.println("勇者様、ありがとうございます！");
   Thread.sleep(2000);
   System.out.println("おかげで、森は平和に戻りました！");
   Thread.sleep(2000);
   System.out.println("お祝いとして、このアップルパイをもらってください！");
   Thread.sleep(3000);
   System.out.println("え？");
   Thread.sleep(2000);
   System.out.println("どうして食べないの？");
   Thread.sleep(2000);
   System.out.println("ちぇっ");
   Thread.sleep(1000);
   System.out.println("毒だとバレたか。");
   Thread.sleep(2000);
   System.out.println("そう。俺様はハ〇ーキティなんかじゃあない。");
   Thread.sleep(2000);
   System.out.println("俺様は魔王だ！死んじまえ！");
   Thread.sleep(3000);
   System.out.println(" (");
   System.out.println(" . ) )");
   System.out.println(" ( (| .");
   System.out.println(" ) )\\/ ( ( (");
   System.out.println(" * ( (( / ))\\)) ( ) )");
   System.out.println(" ( \\ )\\( | ))( ) (|");
   System.out.println(" >) ))/ | )/ \\(( ) \\");
   System.out.println(" ( ( . -. V )/ )( (");
   System.out.println(" \\ / . \\ . \\)) ))");
   System.out.println(" )( ( | | ) . ( /");
   System.out.println(" )( ,')) \\ / \\( `. )");
   System.out.println(" (\\> ,'/__ )) __`. /");
   System.out.println(" ( \\ | / ___ ( \\/ ___ \\ | ( (");
   System.out.println(" \\.) |/ / \\__ __/ \\ \\| ))");
   System.out.println(" . \\. |> \\ | __ | / <| /");
   System.out.println(" )/ \\____/ :..: \\____/ \\ <");
   System.out.println(" ) \\ (|__ . / ;: \\ __| ) (");
   System.out.println(" (( )\\) ~--_ -- -- _--~ / ))");
   System.out.println(" \\ ( | || || | ( /");
   System.out.println(" \\. | ||_ _|| | /");
   System.out.println(" > : | ~V+-I_I_I-+V~ | : (.");
   System.out.println(" ( \\: T\\ _ _ /T : ./");
   System.out.println(" \\ : T^T T-+-T T^T ;<");
   System.out.println(" \\..`_ -+- _' )");
   System.out.println(" ) . `--=.._____..=--'. ./ (");
   System.out.println(" (( ) ( ) ( ) ( )> ");
   System.out.println(" > \\/^/) )) ( ( /(. )) ))._/(__))./ (_.");
   System.out.println(" ( _../ ( \\)) ) \\ ( / \\. ./ || ..__:| _. \\");
   System.out.println(" | \\__. ) | (/ /: :)) | \\/ |( <.._ )| ) )");
   System.out.println(" )) _./ | ) )) __ < | :( :)) .//( : : |");
   System.out.println(" (: < ): --: ^ \\ )( )\\/: / /_/ ) :._) :");
   System.out.println(" \\..) (_.. .. : : : .( \\..:.. ./__. ./");
   System.out.println(" ^ ^ \\^ ^ ^\\/^ ^");
   Thread.sleep(1500);
   alien.hp = 25;
  while (Hero > 0 && alien.hp > 0) {
   Round ++;
   //ターンを回す
   Refresh(skills);
   //スキルを並び替える
   System.out.println(" ");
   System.out.println("Round" + Round);
   Thread.sleep(1000);
   System.out.println("次の行動を選びなさい。");
   Thread.sleep(1000);
   System.out.println("あなたのHP: " + Hero);
   System.out.println("シールド: " + Shield);
   System.out.println("モンスターHP: " + alien.hp);
   Thread.sleep(1000);
   System.out.println("");
   Skill slot1 = randSkill(skills);
   Skill slot2 = randSkill(skills);
   Skill slot3 = randSkill(skills);
   System.out.println("1 " + slot1.name + "：" + slot1.detail);
   System.out.println("2 " + slot2.name + "：" + slot2.detail);
   System.out.println("3 " + slot3.name + "：" + slot3.detail);
   System.out.println("0 回復薬：HPを 6 回復させる。残り："+ Potion + "個");
    //ターン行動
   BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
   try {
    String line = reader.readLine();
    int i = Integer.parseInt(line);
    //自分の行動
    if(i == 1) {
     Skill selectedSkill = slot1;
     alien.hp -= selectedSkill.power;
     Shield += selectedSkill.shield;
     Thread.sleep(500);
     System.out.println(selectedSkill.announce);
     Thread.sleep(1000);
     if (selectedSkill.power > 0) {
     System.out.println(" _____");
     System.out.println(" \\ /");
     System.out.println(" | |");
     System.out.println(".__. | |_____________________________________________");
     System.out.println("| |_________| | \\");
     System.out.println("| | | |________________________________________________\\");
     System.out.println("| |_________| | /");
     System.out.println("|__| | |_____________________________________________ /");
     System.out.println(" | |");
     System.out.println(" | |");
     System.out.println(" /___\\");
      System.out.println(selectedSkill.power + "ダメージを与えた。");
     } else {
      System.out.print("");
     }
     if (selectedSkill.shield > 0) {
      Thread.sleep(1000);
System.out.println(" ____________________ ");
System.out.println("|<><><> | | <><><>|");
System.out.println("|<> | | <>|");
System.out.println("|<> | | <>|");
System.out.println("|<> .--------. <>|");
System.out.println("| | () | |");
System.out.println("|_____| (O\\/O) |_____|");
System.out.println("| \\ /\\ / |");
System.out.println("|------\\ \\/ /------|");
System.out.println("| '.__.' |");
System.out.println("| | | |");
System.out.println(": | | :");
System.out.println(" \\<> | | <>/ ");
System.out.println(" \\<> | | <>/ ");
System.out.println(" \\<> | | <>/ ");
System.out.println(" `\\<> | | <>/' ");
System.out.println(" `-.| |.-` ");
System.out.println(" '--' ");
      System.out.println(selectedSkill.shield + "シールドを得た。");
     } else {
      System.out.print("");
     }
    } else if(i == 2) {
     Skill selectedSkill = slot2;
     alien.hp -= selectedSkill.power;
     Shield += selectedSkill.shield;
     Thread.sleep(500);
     System.out.println(selectedSkill.announce);
     Thread.sleep(1000);
     if (selectedSkill.power > 0) {
     System.out.println(" _____");
     System.out.println(" \\ /");
     System.out.println(" | |");
     System.out.println(".__. | |_____________________________________________");
     System.out.println("| |_________| | \\");
     System.out.println("| | | |________________________________________________\\");
     System.out.println("| |_________| | /");
     System.out.println("|__| | |_____________________________________________ /");
     System.out.println(" | |");
     System.out.println(" | |");
     System.out.println(" /___\\");
      System.out.println(selectedSkill.power + "ダメージを与えた。");
     } else {
      System.out.print("");
     }
     if (selectedSkill.shield > 0) {
      Thread.sleep(1000);
System.out.println(" ____________________ ");
System.out.println("|<><><> | | <><><>|");
System.out.println("|<> | | <>|");
System.out.println("|<> | | <>|");
System.out.println("|<> .--------. <>|");
System.out.println("| | () | |");
System.out.println("|_____| (O\\/O) |_____|");
System.out.println("| \\ /\\ / |");
System.out.println("|------\\ \\/ /------|");
System.out.println("| '.__.' |");
System.out.println("| | | |");
System.out.println(": | | :");
System.out.println(" \\<> | | <>/ ");
System.out.println(" \\<> | | <>/ ");
System.out.println(" \\<> | | <>/ ");
System.out.println(" `\\<> | | <>/' ");
System.out.println(" `-.| |.-` ");
System.out.println(" '--' ");
      System.out.println(selectedSkill.shield + "シールドを得た。");
     } else {
      System.out.print("");
     }
    } else if(i == 3) {
     Skill selectedSkill = slot3;
     alien.hp -= selectedSkill.power;
     Shield += selectedSkill.shield;
     Thread.sleep(500);
     System.out.println(selectedSkill.announce);
     Thread.sleep(1000);
     if (selectedSkill.power > 0) {
     System.out.println(" _____");
     System.out.println(" \\ /");
     System.out.println(" | |");
     System.out.println(".__. | |_____________________________________________");
     System.out.println("| |_________| | \\");
     System.out.println("| | | |________________________________________________\\");
     System.out.println("| |_________| | /");
     System.out.println("|__| | |_____________________________________________ /");
     System.out.println(" | |");
     System.out.println(" | |");
     System.out.println(" /___\\");
      System.out.println(selectedSkill.power + "ダメージを与えた。");
     } else {
      System.out.print("");
     }
     if (selectedSkill.shield > 0) {
      Thread.sleep(1000);
System.out.println(" ____________________ ");
System.out.println("|<><><> | | <><><>|");
System.out.println("|<> | | <>|");
System.out.println("|<> | | <>|");
System.out.println("|<> .--------. <>|");
System.out.println("| | () | |");
System.out.println("|_____| (O\\/O) |_____|");
System.out.println("| \\ /\\ / |");
System.out.println("|------\\ \\/ /------|");
System.out.println("| '.__.' |");
System.out.println("| | | |");
System.out.println(": | | :");
System.out.println(" \\<> | | <>/ ");
System.out.println(" \\<> | | <>/ ");
System.out.println(" \\<> | | <>/ ");
System.out.println(" `\\<> | | <>/' ");
System.out.println(" `-.| |.-` ");
System.out.println(" '--' ");
      System.out.println(selectedSkill.shield + "シールドを得た。");
     } else {
      System.out.print("");
     }
     //
    } else if(i == 666) {
     Hero -= 9999;
     Thread.sleep(500);
     System.out.println("悪魔の数字だ。");
    } else if(i == 777) {
     Hero = 9999;
     Thread.sleep(500);
     System.out.println("パチン神の加護をもらった。今のHPは" + Hero);
    } else if(i == 0) {
      if(Potion > 0) {
       Hero += 6;
      Potion -= 1;
      Thread.sleep(500);
      System.out.println(" .=.");
      System.out.println(" } {");
      System.out.println(" .' '.");
      System.out.println(" / \\");
      System.out.println(" ;'---';");
      System.out.println(" |HEALS|");
      System.out.println(" | .-. |");
      System.out.println(" | '-' |");
      System.out.println(" |'---'|");
      System.out.println(" '._._.'");
      Thread.sleep(500);
      System.out.println("HPが 6 回復した。今のHPは" + Hero);
      }else {
       System.out.println("回復薬がもうない。ツケは認めない。");
      }
    } else {
     Thread.sleep(500);
     System.out.println("注意力が散漫になった。");
    }
    if(alien.hp <= 0) {
     Thread.sleep(1000);
     System.out.println("敵を倒した。");
    } else {
    //敵の死亡判定
     //敵の攻撃力
     if(Round % 3 == 0) {
      alien.power += 3;
      Thread.sleep(1000);
      System.out.println("モンスターが強力な攻撃を仕掛けてきた！痛いかも。");
     } else {
      Thread.sleep(1000);
      System.out.println("モンスターが攻撃を仕掛けてきた。");
     }
     //敵の攻撃
     if(Shield > alien.power) {
      Shield -= alien.power;
      System.out.println(alien.power + "ダメージをガードした。");
     } else if(Shield > 0) {
      Hero = Hero - (alien.power - Shield);
      Thread.sleep(1000);
      System.out.println((alien.power - Shield) + "ダメージを受けた。");
      alien.power = 1;
     } else {
      Hero -= alien.power;
      Thread.sleep(1000);
      System.out.println(alien.power + "ダメージを受けた。");
      Thread.sleep(650);
      alien.power = 1;
     }
    }
   } catch (IOException e) {
    System.out.println(e);
   }catch (NumberFormatException e) {
    System.out.println("数字を入力してください。");
   }
   //ゲーム終了の判定
   if(Hero > 0 && alien.hp > 0) {
    Thread.sleep(1000);
    System.out.println("次の攻撃がきそうだ。");
   } else if(Hero <= 0) {
    Thread.sleep(650);
    System.out.println("You died");
   System.out.println(" |");
   System.out.println(" \\ /");
   System.out.println(" .---.");
   System.out.println(" '-. | | .-'");
   System.out.println(" ___| |___");
   System.out.println(" -= [ ] =-");
   System.out.println(" `---. .---'");
   System.out.println(" __||__ | | __||__");
   System.out.println(" '-..-' | | '-..-'");
   System.out.println(" || | | ||");
   System.out.println(" ||_.-| |-,_||");
   System.out.println(" .-\"` `\"`'` `\"-.");
   System.out.println(" .' '.");
   } else {
    Thread.sleep(650);
    System.out.println("You win");
   }
  }
  }
 }
//------------------------------------------------------------------------
 public static Skill randSkill(ArrayList<Skill> skills) {
  Random rand = new Random();
  int totalWeight = 0;
  for(Skill skill : skills) {
   totalWeight += skill.weight;
  }
  int randomNumber = rand.nextInt(totalWeight); //totalWeightの範囲から整数を選ぶ
  int imaWeight = 0;
  for(Skill skill : skills) {
   imaWeight += skill.weight;
   if (randomNumber < imaWeight) {
    return skill;
   }
   //イメージ：番号付きのコップの水を順次に注ぎ、ある目盛り（randomNumber）に達したら、最後のコップを選定する。
  }
  return skills.get(0);
 }
 public static void Refresh(ArrayList<Skill> skills) {
  Collections.shuffle(skills);
 }
 //並び替えメソッド
}
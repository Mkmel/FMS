//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter
            int state = 0;
            int hunger = 10;
            int fatigue = 50;
            while(true){
                switch (state){
                    case 0:
                        hunger += 2;
                        fatigue += 5;
                        System.out.println("Trabalhando...");
                        System.out.println("Fome: " + hunger);
                        System.out.println("Sono: " + fatigue);
                        MyWait( 4000);
                        if(fatigue >= 50){
                            System.out.println("Bateu um sono....");
                            state = 1;
                            break;
                        }
                        else if(hunger >= 10){
                            System.out.println("Bateu uma fome....");
                            state = 2;
                            break;
                        }
                        break;
                    case 1:
                        fatigue -= 10;
                        if(fatigue < 0){
                            fatigue = Math.max(fatigue, 0);
                        }
                        hunger += 1;
                        System.out.println("Dormindo");
                        System.out.println("Fome: " + hunger);
                        System.out.println("Sono: " + fatigue);
                        MyWait( 4000);
                        if(fatigue == 0){
                            if(hunger < 10){
                                System.out.println("Hora do trabalho");
                                state = 0;
                                break;
                            }
                            else if(hunger >= 10){
                                System.out.println("Bateu uma fome");
                                state = 2;
                                break;
                            }
                        }
                        break;

                    case 2:
                        hunger -= 5;
                        if(hunger < 0){
                            hunger = Math.max(hunger, 0);
                        }
                        System.out.println("Comendo");
                        System.out.println("Fome: " + hunger);
                        System.out.println("Sono: " + fatigue);
                        if(hunger == 0){
                            System.out.println("Estou cheio");
                            System.out.println("Hora do trabalho");
                            state = 0;
                        }
                        MyWait( 4000);
                        break;
                }
            }
            }

            public static void MyWait(int Time){
                try{
                    Thread.sleep(Time);
                } catch (Exception e) {
                    System.out.println("Erro");
                }
            }
        }



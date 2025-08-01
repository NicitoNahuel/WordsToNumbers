import static java.lang.Float.parseFloat;
//problemas a arreglar:
// no incorpora el cero
// si pones varios del mismo tipo de unidad se suman : uno uno uno = 3
// implementar mas de centena de mil
//para que sea mas expandible (a otros idiomas) puedo hacer un enum con estos "distintivos" de cantidad //implementar mapas
// identificar si ingresa de por si un numero ej: trecientos 8 -> 300 <- ! 308 <- :+1:

public class PalabrasANumeros implements WordToNumber{
    @Override
    public int ToNumber(String word){
        word = word.toLowerCase();
        word = word.trim();
        String[] words = word.split(" ");
        return IdentifyWord(words);
    }

    @Override
    public int IdentifyWord(String[] words){
        int i = words.length;
        int num = 0;
        String unity = "pito";
        for (String word : words){
            i--;

            //voy a tener que agregar un if para cuando sea unidad de mil etc. algo con i
            if (word.contains("ientos") || word.contains("cien")){
                num += IdentifyHundred(word);
            }
            else if(word.contains("enta")|| 0 != IsTen(word)){
                int n = IdentifyTen(word);
                if (n!=0) {num += n ;
                } else {
                    num += IsTen(word) ;
                }
            } else if(word.contains("dieci") || word.contains("veinti") ){
               num += SpecialCase(word);
            } else {
                num += IdentifyUnity(word);
            }

//            if (word.equals("millones") || word.equals("millon")){
//
//                if (word.equals("millones")){
//                    num *=1000000;
//                    word.replace("millones", "");
//                }
//                if (word.equals("millon")){
//                    num += 1000000;
//                    word.replace("millon", "");
//                }
//            }

            if (word.contains("mil")){
                if (num!=0){
                    num *= 1000;
                } else {
                    num = 1000;
                }
            }
        }
        return num;
    }

    @Override
    public int SpecialCase(String word){
        int num = (word.contains("veinti"))?20:10;
        word = (word.contains("veinti"))?word.replace("veinti", ""):word.replace("dieci", "") ;
        word.trim();
        return num + IdentifyUnity(word) ;
    }

    @Override
    public  int IsTen(String word){
        return switch (word) {
            case "diez" -> 10;
            case "once" -> 11;
            case "doce" -> 12;
            case "trece" -> 13;
            case "catorce" -> 14;
            case "quince" -> 15;
            default -> 0;
        };
    }

    @Override
    public int IdentifyUnity(String word){

        return switch (word) {
            case "uno" -> 1;
            case "dos" -> 2;
            case "tres" -> 3;
            case "cuatro" -> 4;
            case "cinco" -> 5;
            case "seis" -> 6;
            case "siete" -> 7;
            case "ocho" -> 8;
            case "nueve" -> 9;
            default -> 0;
        };
    }

    @Override
    public int IdentifyTen(String word){
        return switch (word) {
            case "treinta" -> 30;
            case "cuarenta" -> 40;
            case "cincuenta" -> 50;
            case "sesenta" -> 60;
            case "setenta" -> 70;
            case "ochenta" -> 80;
            case "noventa" -> 90;
            default -> 0;
        };
    }

    @Override
    public int IdentifyHundred(String word){
        word = word.replace("ientos", "");
        word = (word.contains("cien"))?"cien":word;
        return switch (word) {
            case "cien" -> 100;
            case "doc" -> 200;
            case "tresc" -> 300;
            case "cuatroc" -> 400;
            case "quin" -> 500;
            case "seic" -> 600;
            case "setec" -> 700;
            case "ochoc" -> 800;
            case "novec" -> 900;
            default -> 0;
        };
    }
//    @Override
//    public int IsANumber(String word){
//        if (0 != parseFloat(word)){
//
//        }
//    }
}



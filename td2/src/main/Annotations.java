/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Valentin L
 */
package main;

public class Annotations {

    public @interface InfosGen {
        public String NomAuteur() default "";

        public String PrenomAuteur() default "";

        public int SeanceCreation() default 1;

        public enum GroupeTD {
            UN, DEUX, TROIS
        };

        public GroupeTD GroupeTD() default GroupeTD.UN;
    }

    public @interface InfosDev {
        public enum EtatQualite {
            PARTIELLE, COMPLETE, FINALISEE
        }

        public EtatQualite EtatQualite() default EtatQualite.PARTIELLE;

        public boolean EtatTest() default false;

        public boolean EtatAutomatisation() default false;
    }

}

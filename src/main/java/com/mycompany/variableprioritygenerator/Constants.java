/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.variableprioritygenerator;

/**
 *
 * @author sst119
 */
public class Constants {
    
    //public static final String MIP_NAME = "neosnidda"; 
    //public static final String MIP_NAME = "satellites3-25"; 
    //public static final String MIP_NAME = "traininstance2"; 
     public static final String MIP_NAME = "roi5aplha10n8"; 
  
    //public static final String MIP_NAME =  "neos-1140050";
     //public static final String MIP_NAME = "opm2-z10-s4";
    
    public static final int RANDOM_SEED_ADD =  20; 
    public static final int RANDOM_SEED = 720000 +  RANDOM_SEED_ADD; 
    
    
    public static final String MIP_FOLDER = "";//  "F:\\temporary files here recovered\\";
    public static final String MIP_FILENAME =MIP_NAME  + ".pre.sav";    
    public static String PRIORITY_LIST_FILENAME = MIP_NAME + "_priorityList.ser";
    
    public static int NUM_VARS_TO_BE_RECORDED  = 50;
    public static int TIME_LIMIT_MINUTES =   MIP_NAME.contains("satellites3")? 90 :   30;
    
    public static int ZERO  = 0;
    public static int ONE  = 1;
    public static int TWO  = 2;
    public static int TEN  = 10;
    public static double MINUS_ONE  = -1.0;
    public static int SIXTY  = 60;
    
    public static int CPX_PARAM_VARSEL = 2; //pseudo cost branching
    public static int CPX_PARAM_NODEFILEIND = 3; //disk and compressed
    public static int CPX_PARAM_HEURFREQ = -1; //disabled
    public static int CPX_PARAM_MIPSEARCH = 1 ; //traditional 
    //public static int CPXPARAM_DistMIP_Rampup_Duration = 1;// unused here, forces dist mip
    
    
    public static int CPX_PARAM_MIPEMPHASIS =3 ;//best-first    
    public static int MAX_THREADS = 32;
    
    public static boolean USE_MODERATE_CUTS = false ; // MIP_NAME.contains("satellite" )   ; 
    
    public static boolean USE_BARRIER_FOR_SOLVING_LP =  MIP_NAME.equals("neoshuahum" )  ||  MIP_NAME.equals("neosirwell" )  
            ||MIP_NAME.equals("neosembley" );
        //    || MIP_NAME.equals("satellites3-40" ); 
            //||MIP_NAME.equals("bnatt500" )  || MIP_NAME.equals(""satellites3-40"" );
    
}

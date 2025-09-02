/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.variableprioritygenerator;

import static com.mycompany.variableprioritygenerator.Constants.*;
import static com.mycompany.variableprioritygenerator.VariablePriorityGenerator.*;
import ilog.concert.IloException;
import ilog.concert.IloNumVar;
import ilog.cplex.IloCplex;
import ilog.cplex.IloCplex.BranchCallback;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 *
 * @author sst119
 */

public class BranchHandler extends BranchCallback {
    
    boolean isCollectionPhase = false;
    public BranchHandler (boolean isCollectionPhase){
        this . isCollectionPhase = isCollectionPhase;
    }
    
    protected void main() throws IloException {
        if ( getNbranches()> ZERO  ){ 
            
            if (isCollectionPhase){
                //get the branches about to be created
                IloNumVar[][] vars = new IloNumVar[TWO][] ;
                double[ ][] bounds = new double[TWO ][];
                IloCplex.BranchDirection[ ][] dirs = new IloCplex.BranchDirection[ TWO][];
                getBranches( vars, bounds, dirs);
                
                //if (upPseudoCostMap.size()%TEN == ZERO)System.out.println("Map size is  "+ upPseudoCostMap.size()) ;

                if (upPseudoCostMap.size() < NUM_VARS_TO_BE_RECORDED)            {
                    upPseudoCostMap.put (  vars[ZERO][ZERO],MINUS_ONE);
                    downPseudoCostMap.put (vars[ZERO][ZERO],MINUS_ONE );
                    
                } else {
                    abort();
                }
            }else {
                //populate the pseudo cost values
                //this will be in single threaded mode
                Set<IloNumVar> keys = new HashSet <IloNumVar> ();
                keys.addAll(upPseudoCostMap.keySet()) ;
                for (IloNumVar var : keys){
                    upPseudoCostMap.put(var, getUpPseudoCost(var)) ;
                    downPseudoCostMap.put (var,getDownPseudoCost(var ) );
                }
                abort();
            }
            
            
            
        }         
    }
    
}

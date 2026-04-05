Readme for the variable priority list generator

File constants: 
---------------

PRIORITY_LIST_FILENAME is the file that is given to every client and server. It includes the variables to branch on in priority order, in case any of them are fractional at a node.

These CPLEX configuration parameters are used

CPX_PARAM_VARSEL = 2 (pseudo cost branching),  

CPX_PARAM_NODEFILEIND = 3 (disk and compressed),  

CPX_PARAM_HEURFREQ = -1 (disabled),  

CPX_PARAM_MIPSEARCH (traditional  search)

BranchHandler:
--------------

A CPLEX branch callback. In the collection phase, it makes a note of all the variables that have been branched on. After that, in the population phase, it makes a note of the up and down pseudo costs of all the variables which were collected in the first phase.

VariablePriorityGenerator:
-----------------------------

main() : solves the MIP for some time or till a sufficient number of variables have been branched on. Uses the branch handler to collect the pseudo costs. Arranges variables in priority order and writes their names to a file on disk for consumption by workers and the master.

savePriorityListToDisk() : save the variable priority file to disk so it can be given to workers and the master server

getWinningVar () : finds the variable that has the highest pseudo cost on one side, and the highest pseudo cost on the other side too (in case of a tie)

Sai

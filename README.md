Readme for the variable priority list generator

File constants: 
---------------

PRIORITY_LIST_FILENAME is the file that is given to every client and server. It includes the variables to branch on in priority order, in case any of them are fractional at a node.

These CPLEX configuration parameters are use 
CPX_PARAM_VARSEL = 2 (pseudo cost branching),  CPX_PARAM_NODEFILEIND = 3 (disk and compressed),  CPX_PARAM_HEURFREQ = -1 (disabled),  CPX_PARAM_MIPSEARCH (traditional  search)




Sai

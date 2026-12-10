#!/bin/sh

# Author : Syed Mehross

mkdir docs/accountdox
mkdir docs/accountredoc
redoc-cli build docs/accountredoc/openapi.yaml -o docs/accountredoc/dataaccessmsaccountibandetail.html
doxygen config-file
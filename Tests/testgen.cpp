#include <iostream>

using namespace std;

int main()
{
  cout << "100 2" << endl;
  for (int i = 0; i < 100; ++i)
	for (int j = i+1; j < 100; ++j)
	  cout << i << " " << j << endl;
  return 0;
}

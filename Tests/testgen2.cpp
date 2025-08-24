#include <iostream>

using namespace std;

int main()
{
  cout << "100 10" << endl;
  for (int i = 0; i < 80; ++i)
	for (int j = 0; j < 10; ++j)
	  {
		int k = (i + j) % 80;
		cout << i << " " << k << endl;
	  }
  return 0;
}

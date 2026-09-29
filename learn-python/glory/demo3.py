# 使用python些一个小工具给文件批量重命名
import os

img_dir_path = "D:\8_my_picture"

def caculate_size(dir_path):
    total_size = 0
    for name in os.listdir(dir_path):
        the_path = os.path.join(dir_path,name)
        if os.path.isdir(the_path):
            total_size += caculate_size(the_path)
        else: 
            total_size += os.path.getsize(the_path)
    return total_size

total_size = caculate_size(img_dir_path)
print(f"{total_size/1024/1024:.0f}MB")







# purpose_dir_path = "D:\8_my_picture\images"

# for file_name in os.listdir(purpose_dir_path):
#     os.remove(os.path.join(purpose_dir_path,file_name))

# os.rmdir(purpose_dir_path)


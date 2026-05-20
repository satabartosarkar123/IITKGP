# Scripts Directory Setup

This guide provides steps to properly set up the scripts, systemd units, and cron jobs on your system.

## 1. Adding Scripts to PATH

Ensure all scripts are placed in `/usr/local/sbin` so they can be executed system-wide:

```sh
sudo cp Scripts/* /usr/local/sbin/
```

Make each script executable:

```sh
sudo chmod +x /usr/local/sbin/*
```

## 2. Configuring Systemd Services

Move all systemd unit files to `/etc/systemd/system/`:

```sh
sudo cp Scripts/systemd/* /etc/systemd/system/
```

Reload systemd to recognize the new units:

```sh
sudo systemctl daemon-reload
```

Enable and start the services as needed:

```sh
sudo systemctl enable <service_name>
sudo systemctl start <service_name>
```

## 3. Updating sudoers File

Edit the sudoers file using:

```sh
sudo visudo
```

Append the contents of `Scripts/sudoer/additions` to the file to grant necessary permissions.

## 4. Updating Crontab

Edit the crontab:

```sh
crontab -e
```

Append the contents of `Scripts/crontab/additions` to schedule tasks automatically.

## 5. Verification

Ensure all configurations are applied correctly:

- Check if scripts are accessible:
  ```sh
  which <script_name>
  ```
- Verify systemd service status:
  ```sh
  sudo systemctl status <service_name>
  ```
- Confirm crontab entries:
  ```sh
  crontab -l
  ```

---

This setup ensures that scripts, systemd services, and scheduled tasks are properly installed and functional.


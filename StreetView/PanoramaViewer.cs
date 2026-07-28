using System;
using System.Windows;
using System.Windows.Controls;
using System.Windows.Media;
using System.Windows.Media.Media3D;

namespace HS175D.StreetView
{
    /// <summary>
    /// WPF Viewport3D that renders a full 360 panorama as an inside-out cylinder - looking around is
    /// just rotating the cylinder (RotationX/RotationY), not moving the camera, so there's no way to
    /// "look up past the top" or otherwise leave the surface. Ported near-verbatim from
    /// GMap.NET_Newest/Testing/Demo.StreetView/PanoramaViewer.cs (that project was a working, tested
    /// implementation - just never wired into an app) - hosted here via ElementHost from
    /// StreetViewPanel.cs since this is a WPF control and HS175D itself is WinForms.
    /// </summary>
    public class PanoramaViewer : Viewport3D
    {
        public double FieldOfView
        {
            get => (double)GetValue(FieldOfViewProperty);
            set => SetValue(FieldOfViewProperty, value);
        }

        public static readonly DependencyProperty FieldOfViewProperty =
            DependencyProperty.Register(nameof(FieldOfView), typeof(double), typeof(PanoramaViewer),
                new PropertyMetadata(0.0, OnFieldOfViewChanged));

        static void OnFieldOfViewChanged(object sender, DependencyPropertyChangedEventArgs e)
        {
            var viewer = (PanoramaViewer)sender;
            if (viewer.Camera is PerspectiveCamera camera)
            {
                camera.FieldOfView = viewer.FieldOfView;
            }
        }

        public ImageSource? PanoramaImage
        {
            get => (ImageSource?)GetValue(PanoramaImageProperty);
            set => SetValue(PanoramaImageProperty, value);
        }

        public static readonly DependencyProperty PanoramaImageProperty =
            DependencyProperty.Register(nameof(PanoramaImage), typeof(ImageSource), typeof(PanoramaViewer),
                new PropertyMetadata(null, OnPanoramaImageChanged));

        static void OnPanoramaImageChanged(object sender, DependencyPropertyChangedEventArgs e)
        {
            var viewer = (PanoramaViewer)sender;
            var brush = new ImageBrush(viewer.PanoramaImage);
            viewer.PanoramaGeometry.BackMaterial = new DiffuseMaterial(brush);
        }

        #region Rotation

        static readonly Vector3D AxisX = new(1, 0, 0);
        static readonly Vector3D AxisY = new(0, 1, 0);
        static readonly Vector3D AxisZ = new(0, 0, 1);

        public static readonly DependencyProperty RotationXProperty =
            DependencyProperty.Register(nameof(RotationX), typeof(double), typeof(PanoramaViewer),
                new UIPropertyMetadata(0.0, (d, args) => ((PanoramaViewer)d).UpdateRotation()));

        public static readonly DependencyProperty RotationYProperty =
            DependencyProperty.Register(nameof(RotationY), typeof(double), typeof(PanoramaViewer),
                new UIPropertyMetadata(0.0, (d, args) => ((PanoramaViewer)d).UpdateRotation()));

        public static readonly DependencyProperty RotationZProperty =
            DependencyProperty.Register(nameof(RotationZ), typeof(double), typeof(PanoramaViewer),
                new UIPropertyMetadata(0.0, (d, args) => ((PanoramaViewer)d).UpdateRotation()));

        public double RotationX { get => (double)GetValue(RotationXProperty); set => SetValue(RotationXProperty, value); }
        public double RotationY { get => (double)GetValue(RotationYProperty); set => SetValue(RotationYProperty, value); }
        public double RotationZ { get => (double)GetValue(RotationZProperty); set => SetValue(RotationZProperty, value); }

        void UpdateRotation()
        {
            Quaternion qx = new(AxisX, RotationX);
            Quaternion qy = new(AxisY, RotationY);
            Quaternion qz = new(AxisZ, RotationZ);
            PanoramaRotation.Quaternion = qx * qy * qz;
        }

        QuaternionRotation3D PanoramaRotation { get; set; } = new();

        #endregion

        public ModelVisual3D PanoramaObject { get; private set; } = new();
        public GeometryModel3D PanoramaGeometry { get; private set; } = new();

        public PanoramaViewer()
        {
            InitializeViewer();
        }

        void InitializeViewer()
        {
            var camera = new PerspectiveCamera
            {
                Position = new Point3D(0, 0, 0),
                UpDirection = new Vector3D(0, 1, 0),
                LookDirection = new Vector3D(0, 0, 1),
                FieldOfView = 80
            };
            Camera = camera;
            FieldOfView = 80;

            var lightModel = new ModelVisual3D
            {
                Content = new DirectionalLight(Colors.White, new Vector3D(0, 0, 1))
            };
            Children.Add(lightModel);

            PanoramaGeometry.Geometry = CreateGeometry();
            PanoramaObject.Content = PanoramaGeometry;

            var rotateTransform = new RotateTransform3D();
            double scale = 1.0;
            var scaleTransform = new ScaleTransform3D { ScaleX = scale, ScaleY = scale * 1.65, ScaleZ = scale };

            var group = new Transform3DGroup();
            group.Children.Add(scaleTransform);
            group.Children.Add(rotateTransform);
            rotateTransform.Rotation = PanoramaRotation;
            PanoramaObject.Transform = group;

            Children.Add(PanoramaObject);
        }

        static Geometry3D CreateGeometry()
        {
            const int tDiv = 64;
            const int yDiv = 64;
            double maxTheta = 360.0 / 180.0 * Math.PI;
            const double minY = -1.0;
            const double maxY = 1.0;

            double dt = maxTheta / tDiv;
            double dy = (maxY - minY) / yDiv;

            var mesh = new MeshGeometry3D();

            for (int yi = 0; yi <= yDiv; yi++)
            {
                double y = minY + yi * dy;
                for (int ti = 0; ti <= tDiv; ti++)
                {
                    double t = ti * dt;
                    mesh.Positions.Add(GetPosition(t, y));
                    mesh.Normals.Add((Vector3D)GetPosition(t, y));
                    mesh.TextureCoordinates.Add(GetTextureCoordinate(t, y));
                }
            }

            for (int yi = 0; yi < yDiv; yi++)
            {
                for (int ti = 0; ti < tDiv; ti++)
                {
                    int x0 = ti, x1 = ti + 1;
                    int y0 = yi * (tDiv + 1), y1 = (yi + 1) * (tDiv + 1);

                    mesh.TriangleIndices.Add(x0 + y0);
                    mesh.TriangleIndices.Add(x0 + y1);
                    mesh.TriangleIndices.Add(x1 + y0);

                    mesh.TriangleIndices.Add(x1 + y0);
                    mesh.TriangleIndices.Add(x0 + y1);
                    mesh.TriangleIndices.Add(x1 + y1);
                }
            }

            mesh.Freeze();
            return mesh;
        }

        static Point3D GetPosition(double t, double y)
        {
            double r = Math.Sqrt(1 - y * y);
            return new Point3D(r * Math.Cos(t), y, r * Math.Sin(t));
        }

        static System.Windows.Point GetTextureCoordinate(double t, double y)
        {
            Matrix tYtoUV = new();
            tYtoUV.Scale(1 / (2 * Math.PI), -0.5);
            return new System.Windows.Point(t, y) * tYtoUV;
        }
    }
}
